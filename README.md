# DCN Lab (CSL56): Java programs and NS3 simulations

Corrected, tested versions of the lab codes, written in the same style as they are typed in the lab.

## Java (Part A)

| File | Exercises | Question |
|---|---|---|
| `TcpServer.java` + `TcpClient.java` | 1A, 8A | Client sends a file name, server sends back the file contents (TCP) |
| `UdpServer.java` + `UdpClient.java` | 2A, 9A | Client sends data, server receives it (UDP), type `exit` to stop |
| `Dijkshtra.java` | 3A, 10A | Shortest path, Dijkstra |
| `bellmanford1.java` | 4A, 7A, 11A, 14A | Shortest path, Bellman-Ford (detects negative cycles) |
| `crc.java` | 5A, 12A | Error detection, CRC-CCITT (16 bits) |
| `hamming1.java` | 6A, 13A | Error detection and correction, Hamming code |

```bash
cd java
javac *.java
java Dijkshtra
```
For TCP and UDP, open two terminals and start the **server first** (`java TcpServer`, then `java TcpClient`). Both use port 5000. For TCP, create a file such as `test.txt` in the server's folder and enter its name in the client.

### Sample input and output
- **Dijkstra / Bellman-Ford** (999 = no edge):
  - Dijkstra, 5 vertices, source 0: `0 10 999 30 100 / 999 0 50 999 999 / 999 999 0 999 10 / 999 999 20 0 60 / 999 999 999 999 0` gives 1:10, 2:50, 3:30, 4:60
  - Bellman-Ford, source 0: `0 6 999 7 999 / 999 0 5 8 -4 / 999 -2 0 999 999 / 999 999 -3 0 9 / 2 999 7 999 0` gives 1:2, 2:4, 3:7, 4:-2
- **CRC**: data `1101011011` gives CRC `1011111011001101` and codeword `11010110111011111011001101`. Enter `same` for no error, or change any bit to see an error detected.
- **Hamming**: data `1011` gives codeword `0110011`. Received `0110001` gives syndrome 6, corrected to `0110011`.

## NS3 (Part B), ns-3.39

Copy a file into `scratch/` of `ns-allinone-3.39/ns-3.39`, then run it from that folder.

| File | Exercise | Base example it was made from |
|---|---|---|
| `q5b.cc` | 5B: wired network, CBR over UDP, packets dropped | `examples/traffic-control/traffic-control.cc` |
| `q6b.cc` | 6B: four-node network, TCP n0→n3 and UDP n1→n3 | `examples/traffic-control/traffic-control.cc` |
| `q7b_ess.cc` | 7B, 9B: wireless Extended Service Set | `examples/tutorial/third.cc` |
| `q8b_adhoc.cc` | 8B: infrastructure-less (ad hoc) network, two flows | `examples/wireless/wifi-simple-adhoc.cc` |
| `q11b_tcp_variants.cc` | 11B: TCP Reno vs Tahoe | `examples/tcp/tcp-variants-comparison.cc` |

```bash
cp q5b.cc ~/ns-allinone-3.39/ns-3.39/scratch/
cd ~/ns-allinone-3.39/ns-3.39
./ns3 run "scratch/q5b --bw=5Mbps --queuesize=10p"
```

### Commands and results (tested on ns-3.39)
| Exercise | Command | Result |
|---|---|---|
| 5B | `./ns3 run "scratch/q5b --bw=5Mbps --queuesize=10p"` | Tx 6284, Rx 3859, **2425 dropped** (2 Mbps: 4734 dropped, 10 Mbps: 0) |
| 6B | `./ns3 run scratch/q6b` | **TCP sent 3565**, **UDP sent 3712**. Flow 2 is TCP ACKs from n3 back to n0. |
| 7B / 9B | `./ns3 run scratch/q7b_ess` | Tx 39278, Rx 5468, throughput 4.97 Mbps (the AP's 5 Mbps link is the limit) |
| 8B | `./ns3 run scratch/q8b_adhoc` | Flow 1 (n1→n0) 0.414 Mbps, flow 2 (n2→n3) 0.402 Mbps: the two flows share one 1 Mbps channel |
| 11B | `./ns3 run "scratch/q11b_tcp_variants --transport_prot=TcpLinuxReno --prefix_name=Reno"` then the same with `TcpNewReno --prefix_name=NewReno` | Results go to files: `Reno.flowmonitor` (XML: tx/rx/lost per flow) and `Reno-cwnd.data` (congestion window over time) |

### Notes
- **11B:** ns-3 has no TCP Tahoe class. Compare Reno (`TcpLinuxReno`) with `TcpNewReno` and explain Tahoe from theory. On 3 duplicate ACKs, Tahoe drops cwnd to 1 and restarts slow start, while Reno halves cwnd (fast recovery). Add `--num_flows=3 --error_p=0.001` to see a bigger difference. `tracing = true` also writes a large `-ascii` file (about 100 MB per run), which can be deleted.
- **Visualizer:** add `--vis` to any run command if ns-3 was built with Python bindings (`./ns3 configure --enable-examples --enable-python-bindings`).

## Wireshark (Part B)

Step-by-step capture instructions and model answers for every detailed question in the question bank:

| File | Exercises | Topic |
|---|---|---|
| [`wireshark/1B_HTTP.md`](wireshark/1B_HTTP.md) | 1B | HTTP: GET/response, conditional GET, long documents, embedded objects, authentication |
| [`wireshark/2B_IP_ICMP.md`](wireshark/2B_IP_ICMP.md) | 2B, 13B | IP and ICMP: header fields and fragmentation |
| [`wireshark/3B_DNS.md`](wireshark/3B_DNS.md) | 3B, 12B | DNS: queries, responses, nslookup |
| [`wireshark/4B_DHCP.md`](wireshark/4B_DHCP.md) | 4B, 10B | DHCP: Discover/Offer/Request/ACK, release, lease |

Answers marked *(your value)* depend on your own capture. Windows equivalents are given for the Linux-only commands (`ping -l` instead of `ping -s`, `ipconfig /all` instead of `nmcli`, `ipconfig /release` and `/renew` instead of `dhclient`).
