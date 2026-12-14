# 2B / 13B: Trace Internet Protocol (IP) and ICMP

Question bank: detailed question 4.

## Setup
1. Start a capture on **WiFi** in Wireshark.
2. In Command Prompt or PowerShell, ping with normal-size packets, then with 2000-byte packets:
   ```
   ping www.msrit.edu
   ping -l 2000 www.msrit.edu
   ```
   The question bank's `ping -s 2000` is the **Linux** command. On Windows, the size option is `-l`.
3. Stop the capture and filter with **`icmp`**.

If the pings show "Request timed out", the server is blocking replies. That's fine: every question is about the **Echo Request** packets your computer sends.

Click an Echo Request and expand **Internet Protocol Version 4** in the middle pane. Where it says *(your value)*, copy it from your own capture.

---

## Normal-size pings (a–f)

**a) What is the IP address of your computer?**
> The **Source** address of the first Echo Request: *(your IP, e.g. 192.168.1.5)*

**b) What is the value in the upper-layer protocol field?**
> `Protocol: ICMP (1)`. The value is **1**, which means ICMP.

**c) How many bytes are in the IP header? How many in the payload? How did you work it out?**
> `Header Length: 20 bytes`. `Total Length:` *(your value; 60 on Windows, 84 on Linux)*.
> Payload = Total Length − Header Length = *(e.g. 60 − 20 = 40)* bytes. That's the 8-byte ICMP header plus the ping data (32 bytes on Windows, 56 on Linux).

**d) Has this datagram been fragmented? How can you tell?**
> **No.** Under **Flags**, `More fragments: Not set`, and `Fragment Offset: 0`. A datagram that's neither marked "more fragments" nor offset into a larger one is a single, unfragmented datagram.

**e) Which fields always change from one datagram to the next?**
Click through the Echo Requests one by one.
> **Identification** (it increases for each new datagram) and **Header Checksum** (it changes because the Identification changed).

**f) Which fields stay constant?**
> Version (4), Header Length (20), Differentiated Services, Total Length, Flags, Fragment Offset, Time to Live, Protocol (ICMP), Source IP and Destination IP.

---

## 2000-byte pings (g–i)
2000 bytes of data is more than the Ethernet/Wi-Fi limit (MTU) of **1500 bytes**, so IP must split it.

Wireshark reassembles fragments, so the Echo Request line now shows the *last* piece. To see each fragment separately, use the filter:
```
ip.flags.mf == 1 || ip.frag_offset > 0
```

**g) Has the first 2000-byte Echo Request been fragmented?**
> **Yes**, into **2** IP datagrams. 2008 bytes of ICMP (8-byte header + 2000 data) don't fit in one 1500-byte datagram.

**h) First fragment: what shows it's fragmented? What shows it's the first? How long is it?**
Click the first fragment (shown as **Fragmented IP protocol**).
> - `More fragments: Set` shows the datagram **has been fragmented**.
> - `Fragment Offset: 0` shows it's the **first** fragment.
> - `Total Length: 1500` bytes (20 header + 1480 data).

**i) Second fragment: what shows it isn't the first? Are there more? Which fields changed?**
> - `Fragment Offset: 1480` (not 0) shows it's **not the first** fragment.
> - `More fragments: Not set` shows there are **no more** fragments: this is the last one.
> - Fields that changed between the two fragments: **Total Length** (1500 → *(your value, e.g. 548)*), **More fragments** flag (set → not set), **Fragment Offset** (0 → 1480) and **Header Checksum**. The **Identification** stays the **same**, which is how the receiver knows the fragments belong together.
