# 3B / 12B: Trace Domain Name System (DNS)

Question bank: detailed question 3.

## Setup (Windows)
1. **Clear the DNS cache**, otherwise no query is sent. In Command Prompt:
   ```
   ipconfig /flushdns
   ```
2. **Turn off "secure DNS" in the browser.** When it's on, DNS is encrypted and Wireshark shows no DNS packets.
   - Chrome: Settings → Privacy and security → Security → *Use secure DNS* → **Off**
   - Edge: Settings → Privacy, search, and services → *Use secure DNS* → **Off**
3. Start a capture on **WiFi**, open **http://www.ietf.org** in an Incognito window, wait for it to load, and stop.
4. Filter with **`dns`**.

You may see several queries for www.ietf.org with types **A**, **AAAA** and **HTTPS**. Answer using the **type A** query and its response. Where it says *(your value)*, copy it from your own capture.

---

## www.ietf.org (a–g)

**a) Are the DNS query and response sent over UDP or TCP?**
> **UDP.** The middle pane shows **User Datagram Protocol** under each DNS packet.

**b) Destination port of the query? Source port of the response?**
Expand **User Datagram Protocol** in each.
> Query destination port: **53**. Response source port: **53**. Port 53 is the DNS server port.

**c) Where was the query sent? What's your local DNS server? Are they the same?**
The hint says `nmcli`, which is Linux-only. On Windows, run `ipconfig /all` and find **DNS Servers** under your Wi-Fi adapter.
> The query went to *(your IP)*. `ipconfig /all` shows the DNS server *(your IP)*. **They're the same**: queries go to your configured local DNS server.

**d) What type of query is it? Does it contain any answers?**
Expand **Domain Name System (query)** → **Queries**.
> **Type A** (host address, IPv4). `Answer RRs: 0`, so it contains **no answers**.

**e) How many answers are in the response? What does each contain?**
Expand **Domain Name System (response)** → **Answers**.
> *(your number, often 2)* answers. Each one contains the **name** (www.ietf.org), **type** (A), **class** (IN), **TTL** (how long it may be cached) and an **IPv4 address**: *(your addresses)*. A **CNAME** answer gives an alias name instead of an address.

**f) Does the destination of the next TCP SYN match an address from the DNS response?**
Filter `tcp.flags.syn==1 && tcp.flags.ack==0` and look at the first SYN after the DNS response.
> **Yes.** The SYN goes to *(your IP)*, one of the addresses in the DNS response. The browser connects to the address DNS returned. The port is 443, because ietf.org redirects to HTTPS.

**g) Does the host send new DNS queries before retrieving each image?**
> **No.** The images are on the same domain, whose address is already cached from the first query. Only images on a *different* domain would trigger a new query.

---

## nslookup -type=NS mit.edu (h–j)
Start a new capture, then in Command Prompt run:
```
nslookup -type=NS mit.edu
```
Stop and filter `dns`. Ignore any query ending in `in-addr.arpa` (type PTR): that's nslookup looking up the server's own name.

**h) Where was the query sent? Is it your default local DNS server?**
> To *(your IP)*. **Yes**, the same server as in (c): nslookup uses the default server.

**i) What type of query is it? Any answers?**
> **Type NS** (name server). **No answers** (`Answer RRs: 0`).

**j) Which MIT name servers are given? Are their IP addresses provided?**
Expand **Answers** in the response. The Command Prompt output shows the same list.
> *(your list; currently Akamai servers such as `usc2.akam.net`, `asia1.akam.net`, `ns1-37.akam.net`)*. For the addresses, check **Additional records**: if `Additional RRs: 0`, **no, only the names are given**. If it lists A records, **yes**, and quote them.
