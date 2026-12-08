from urllib.parse import urlsplit


def classify_url(url):
    try:
        if any(c.isspace() or ord(c) < 32 or ord(c) == 127 for c in url):
            return None
        parts = urlsplit(url)
        if parts.scheme.lower() not in ("http", "https") or not parts.hostname:
            return None
        if parts.username is not None or parts.password is not None:
            return None
        _ = parts.port
        return parts.scheme.lower()
    except ValueError:
        return None


if __name__ == "__main__":
    print("WEBSITE URL CHECKER")
    scheme = classify_url(input("\nEnter a website URL: ").strip())
    if scheme == "https":
        print("HTTPS scheme: the certificate and site have not been verified.")
    elif scheme == "http":
        print("HTTP scheme: no TLS is indicated by this URL.")
    else:
        print("Invalid or unsupported HTTP(S) URL.")
