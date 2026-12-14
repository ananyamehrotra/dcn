# 1B: Trace Hypertext Transfer Protocol (HTTP)

Question bank: detailed questions 1 (Part A) and 2 (Part B).

## Setup
1. Open Wireshark and double-click **WiFi** (the interface with the moving activity line) to start capturing.
2. Type `http` in the **Apply a display filter** bar and press Enter.
3. Use an **Incognito / Private** browser window, so the cache starts empty.
4. Always type the address with **`http://`**, not https. HTTPS is encrypted, so Wireshark can't show the HTTP inside it.
5. Start a **new capture** (blue fin icon) for each URL below, and stop it (red square) when the page has loaded.

Click a packet in the top pane, then expand **Hypertext Transfer Protocol** in the middle pane to see its headers.

Where it says *(your value)*, copy the exact text from your own capture.

---

## Part A: the basic HTTP GET/response
URL: `http://gaia.cs.umass.edu/wireshark-labs/HTTP-wireshark-file1.html`

You'll see two lines: `GET /wireshark-labs/HTTP-wireshark-file1.html HTTP/1.1` and `HTTP/1.1 200 OK`.

**a) Is your browser running HTTP 1.0 or 1.1? What version is the server running?**
> The GET line ends with `HTTP/1.1`, so the browser uses **HTTP/1.1**. The response starts with `HTTP/1.1`, so the server also uses **HTTP/1.1**.

**b) What languages does your browser accept?**
Click the GET → `Accept-Language:`.
> *(your value, e.g. `en-US,en;q=0.9`)*

**c) What status code was returned?**
> **200 OK**

**d) When was the HTML file last modified at the server?**
Click the **200 OK** response (not the GET) → `Last-Modified:`.
> *(your date)*. Shortcut: the filter `http.last_modified` shows only the packet with this field.

**e) How many bytes of content are returned?**
Same response → `Content-Length:`.
> *(your value, usually 128)* bytes, from the `Content-Length` header.

---

## Part A: the conditional GET/response
URL: `http://gaia.cs.umass.edu/wireshark-labs/HTTP-wireshark-file2.html`

Open the page, wait for it to load, then **press F5 once** to reload it (not Ctrl+F5), and stop the capture. You should see 2 GETs and 2 responses.

**f) First GET: is there an `If-Modified-Since` line?**
> **No.** The browser has no cached copy of the file yet.

**g) Did the server explicitly return the contents of the file? How can you tell?**
Click the first response and scroll to the bottom of the middle pane.
> **Yes.** The status is **200 OK**, `Content-Length` is *(your value)* bytes, and the HTML text of the file appears under **Line-based text data: text/html**.

**h) Second GET: is there an `If-Modified-Since:` line? What follows it?**
> **Yes:** `If-Modified-Since:` *(your date)*. This is the same date as the `Last-Modified` header in the first response. The browser asks the server to send the file only if it has changed since then.

**i) Status code and phrase of the second response? Were the contents returned?**
> **304 Not Modified.** The contents were **not** returned: there's no Line-based text data section. The file hasn't changed, so the browser uses its cached copy. This saves bandwidth.

If the second GET has no `If-Modified-Since`, press F5 once more and check again.

---

## Part B: retrieving long documents
URL: `http://gaia.cs.umass.edu/wireshark-labs/HTTP-wireshark-file3.html`

**a) How many HTTP GET request messages were sent?**
> **1**, for `HTTP-wireshark-file3.html`. A `GET /favicon.ico` is the browser asking for the tab icon and isn't part of the page.

**b) How many data-containing TCP segments carried the single HTTP response?**
Click the 200 OK response. Above Hypertext Transfer Protocol there's a line like `[4 Reassembled TCP Segments (4861 bytes): #12(1448), ...]`.
> *(your N, usually 4)* segments. The file is too large for one segment, so TCP split it and Wireshark reassembled it.

**c) Status code and phrase?**
> **200 OK**

---

## Part B: HTML documents with embedded objects
URL: `http://gaia.cs.umass.edu/wireshark-labs/HTTP-wireshark-file4.html`

**d) How many GET requests were sent? To which Internet addresses?**
Count the GET lines and read the **Destination** column.
> **3**: one for the page and one for each of the 2 images. They were sent to *(your IPs, e.g. 128.119.245.12 for gaia.cs.umass.edu)* and *(the second image server's IP)*. The two images come from two different servers.

**e) Were the two images downloaded serially or in parallel?**
Compare the **Time** column of the two image GETs and their responses.
> If the second image's GET was sent **before** the first image's response arrived, they were downloaded **in parallel**. Modern browsers open several TCP connections at once, so this is the usual result. If each GET waited for the previous response, it was **serial**. Quote your timestamps.

---

## Part B: HTTP authentication
URL: `http://gaia.cs.umass.edu/wireshark-labs/protected_pages/HTTP-wireshark-file5.html`
Username: `wireshark-students` / password: `network`

**f) Server's response to the first GET?**
> **401 Unauthorized.** The page is protected and the first request had no credentials.

**g) What new field is in the second GET?**
> **`Authorization: Basic d2lyZXNoYXJrLXN0dWRlbnRzOm5ldHdvcms=`**
> The text after "Basic" is `wireshark-students:network` encoded in **base64**. That's an encoding, not encryption, so anyone capturing the packet can decode it. HTTP Basic authentication isn't secure without HTTPS.
