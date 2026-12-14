# 4B / 10B: Trace Dynamic Host Configuration Protocol (DHCP)

Question bank: detailed question 5.

## Setup
The question bank uses the **Linux** commands `dhclient -r` (release) and `dhclient eth0` (renew). On **Windows**, use:
```
ipconfig /release
ipconfig /renew
```
Run Command Prompt **as Administrator**. Your internet drops between release and renew; that's expected.

1. Start a capture on **WiFi** and filter with **`dhcp`**.
2. Run `ipconfig /release`, then `ipconfig /renew`. This gives a **Release** and then the four-message **Discover / Offer / Request / ACK** exchange.
3. Run `ipconfig /renew` once more. This gives the **second set**: just **Request / ACK**, because you already have an address.
4. Stop the capture.

Click a DHCP packet and expand **Dynamic Host Configuration Protocol** in the middle pane. Where it says *(your value)*, copy it from your own capture.

---

**Are DHCP messages sent over UDP or TCP?**
> **UDP.** The client uses port **68** and the server uses port **67**.

**a) What is the link-layer (Ethernet) address of your host?**
> The **Source** under **Ethernet II** in the Discover message, also shown as `Client MAC address` in the DHCP part: *(your MAC, e.g. a4:5e:60:xx:xx:xx)*

**b) Which values differentiate the Discover from the Request?**
> - **Option 53, DHCP Message Type:** `Discover (1)` vs `Request (3)`.
> - The Request also carries **Option 50, Requested IP Address** (the address that was offered) and **Option 54, DHCP Server Identifier** (which server's offer it's accepting). The Discover has neither.

**c) Transaction IDs of the first four messages and of the second Request/ACK set? What's the purpose?**
> - First set (Discover/Offer/Request/ACK): all four have the **same** `Transaction ID`: *(your value, e.g. 0x3a5b7c9d)*.
> - Second set (Request/ACK): a **different** ID *(your value)*, but the same for both of those two messages.
> - **Purpose:** the client uses it to match each reply to its own request. Many clients may be talking to the server at once.

**d) The IP address isn't set until the end of the exchange, so what source/destination IPs are used?**
Read the Source and Destination columns.

| Message | Source IP | Destination IP |
|---|---|---|
| Discover | 0.0.0.0 | 255.255.255.255 |
| Offer | *(server IP)* | 255.255.255.255 *(or the offered IP)* |
| Request | 0.0.0.0 | 255.255.255.255 |
| ACK | *(server IP)* | 255.255.255.255 *(or the offered IP)* |

> The client has no address yet, so it uses **0.0.0.0** as its source and **broadcasts** to **255.255.255.255**. Some servers reply to the offered address directly instead of broadcasting, so write what your capture shows.

**e) What is the IP address of your DHCP server?**
> The Offer's source address, also in **Option 54, DHCP Server Identifier**: *(your value, often your router, e.g. 192.168.1.1)*

**f) What IP address is offered? Which message contains it?**
> The **Offer** message, in the field `Your (client) IP address:` *(your value)*.

**g) What values show there's no relay agent? Is there one in your experiment?**
> `Relay agent IP address: 0.0.0.0` means there's **no relay agent**: the server is on the same network. On a home Wi-Fi network it will be 0.0.0.0, so **no relay agent**. If it shows another address, that's the relay agent's IP.

**h) What is the purpose of the lease time? How long is yours?**
> The lease time is how long the client may use the address before it must renew it, so unused addresses return to the pool. Yours: **Option 51, IP Address Lease Time:** *(your value, e.g. 1 day / 86400 s)*.

**i) What is the purpose of the Release message? Does the server acknowledge it?**
> The **Release** tells the server the client is giving up its address, so the server can return it to the pool. **No acknowledgement** is sent: in the capture there's no reply after the Release. If the Release is lost, the address is only freed when the lease expires.
