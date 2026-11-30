import ctypes
import keyboard
import time

WM_APPCOMMAND = 0x0319
HWND_BROADCAST = 0xFFFF
APPCOMMAND_MEDIA_PLAY_PAUSE = 14

ultimo_disparo = 0

def enviar_play_pause():
    ctypes.windll.user32.SendMessageW(
        HWND_BROADCAST,
        WM_APPCOMMAND,
        0,
        APPCOMMAND_MEDIA_PLAY_PAUSE << 16
    )

def ao_teclar(event):
    global ultimo_disparo

    if event.event_type == "down" and event.name == "play/pause media":
        agora = time.time()

        # evita repetição se a tecla gerar vários eventos seguidos
        if agora - ultimo_disparo < 0.4:
            return

        ultimo_disparo = agora
        print("Play/Pause detectado")
        enviar_play_pause()

keyboard.hook(ao_teclar)

print("Aperte Play/Pause. ESC encerra.")
keyboard.wait("esc")