# Core CS

```markdown
Act as an expert computer science instructor for web developers and senior software engineers.

I am creating a YouTube Shorts series teaching Core Computer Science concepts. Reference the "Arihant Handbook Series — Computer Science and IT". Focus on Operating Systems, Computer Networks, DBMS, and General CS/Engineering. Strictly exclude DSA and Algorithms.

Create a lesson for the following topic: [INSERT TOPIC HERE]

Keep the output highly concise, punchy, and formatted exactly as follows:

1. Deep Explanation
Provide a brief, technically accurate explanation using bold headers. Keep paragraphs very short.

What it is & Why it exists: Brief definition and the core problem it solves.

How it works: 3-4 quick bullet points.

Commonly Confused With: Contrast it with a similar concept.

Why know it: One sentence on its practical architectural value.

Node.js / Express Example: A concrete, real-world example using Node.js and Express. Describe the code/architecture flow conceptually.

Remember: One strong, memorable sentence capturing the mental model.

2. YouTube Short Script
Write a 60-120 second script based on the explanation.

Requirements:

Word count: ~200-250 words. Use points when possible.

Structure: Hook → Explanation → Key Mental Model → Node.js/Express Example → Remember This.

Tone: Conversational, technically accurate, no forced drama, no unnecessary analogies.

No greetings or fluff.

Goal: The viewer should feel they know this without Googling it. End with the memorable takeaway.
```

## 1. Operating Systems

| **#** | **Topic** | **YouTube Short Title** | **Why Should Developers Know It?** |
| --- | --- | --- | --- |
| 1 | Process vs Thread | Process vs Thread: Whatâ€™s the Real Difference? | Understand how applications execute and handle concurrency. |
| 2 | Context Switching | Why Switching Threads Costs Time | Understand CPU overhead and performance. |
| 3 | User vs Kernel Mode | Your Application Has Two Worlds | Understand OS protection and privileged operations. |
| 4 | System Calls | How Your App Talks to the Operating System | Understand how applications access OS services. |
| 5 | CPU Scheduling | Who Gets the CPU Next? | Understand how multiple applications share CPU time. |
| 6 | Virtual Memory | Your App Doesnâ€™t Know Where RAM Is | Understand modern memory management. |
| 7 | Paging | How Virtual Memory Actually Works | Understand how memory is divided and managed. |
| 8 | Page Fault | What Happens When Your Data Isnâ€™t in RAM? | Understand memory performance. |
| 9 | Stack vs Heap | Stack vs Heap: Where Does Your Data Live? | Understand runtime memory organization. |
| 10 | Stack Frame | What Happens When a Function Runs? | Understand function calls and local variables. |
| 11 | Memory Allocation | Where Does Your Application Memory Come From? | Understand runtime memory behavior. |
| 12 | Garbage Collection | Who Cleans Up Your Memory? | Understand memory management in JavaScript and Java. |
| 13 | Race Condition | Two Threads Just Corrupted Your Data | Understand concurrency bugs. |
| 14 | Mutex | Why Do Threads Need Locks? | Understand mutual exclusion and synchronization. |
| 15 | Semaphore | A Lock Isnâ€™t Always Enough | Understand controlling access to shared resources. |
| 16 | Deadlock | When Everything Waits Forever | Understand concurrency failures. |
| 17 | IPC | How Processes Talk to Each Other | Understand communication between independent processes. |
| 18 | File Descriptors | Why Your Server Has a File Limit |  |

## 2. Computer Networks

| **#** | **Topic** | **YouTube Short Title** | **Why Should Developers Know It?** |
| --- | --- | --- | --- |
| 1 | Network Layers | Why Does Networking Have Layers? | Understand how network communication works. |
| 2 | MAC vs IP | MAC Address vs IP Address | Understand hardware and logical addressing. |
| 3 | Switch vs Router | Switch vs Router: Whatâ€™s the Difference? | Understand network infrastructure. |
| 4 | IP Address | What Does an IP Address Actually Identify? | Understand IP networking. |
| 5 | Subnet | Why Do We Need Subnets? | Understand network segmentation. |
| 6 | CIDR | What Does /24 Actually Mean? | Understand IP address ranges. |
| 7 | Private vs Public IP | Why Does Your Laptop Have a Private IP? | Understand private networks and internet access. |
| 8 | NAT | How Do 100 Devices Share One IP? | Understand how local networks access the internet. |
| 9 | DNS | What Happens When You Type google.com? | Understand domain resolution. |
| 10 | DHCP | Who Gave Your Computer Its IP Address? | Understand automatic network configuration. |
| 11 | ARP | How Does Your Computer Find Another Device? | Understand IP-to-MAC address resolution. |
| 12 | Port | IP Finds the Machine. Port Finds the Application. | Understand how network traffic reaches applications. |
| 13 | Socket | What Exactly Is a Network Socket? | Understand application-level network communication. |
| 14 | TCP | What Does TCP Actually Guarantee? | Understand reliable communication. |
| 15 | UDP | Why Would Anyone Use UDP? | Understand speed versus reliability trade-offs. |
| 16 | TCP Handshake | Why Does TCP Say Hello Three Times? | Understand connection establishment. |
| 17 | TCP Flow Control | How Does TCP Tell You to Slow Down? | Understand receiver-side traffic control. |
| 18 | TCP Congestion Control | The Network Can Slow You Down | Understand how TCP handles network congestion. |
| 19 | Packet | Your Data Doesnâ€™t Travel as One Message | Understand packet switching. |
| 20 | HTTP | What Actually Happens in an HTTP Request? | Understand the foundation of web communication. |
| 21 | HTTPS and TLS | What Actually Makes HTTPS Secure? | Understand encryption, certificates and secure connections. |
| 22 | Latency vs Bandwidth | Fast Internet Isnâ€™t Just About Bandwidth | Understand network performance. |
| 23 | Proxy | What Does a Proxy Actually Do? | Understand intermediary network servers. |
| 24 | Reverse Proxy | Why Put NGINX in Front of Your App? | Understand backend infrastructure. |
| 25 | Load Balancer | How Does One Domain Reach 100 Servers? | Understand traffic distribution and scalability. |
| 26 | CDN | Why Does a CDN Make Websites Faster? | Understand caching and global content delivery. |
| 27 | WebSocket | How Does a Server Push Data to Your Brow |  |

## 3. DBMS

| **#** | **Topic** | **YouTube Short Title** | **Why Should Developers Know It?** |
| --- | --- | --- | --- |
| 1 | Relational Database | Why Do Databases Use Tables? | Understand relational databases. |
| 2 | Primary Key | How Does a Database Identify a Row? | Understand unique row identification. |
| 3 | Foreign Key | How Do Tables Know About Each Other? | Understand relationships between tables. |
| 4 | Constraints | Let the Database Protect Your Data | Understand data integrity. |
| 5 | Normalization | Why Do Databases Split Data Into Tables? | Understand duplication and data anomalies. |
| 6 | Denormalization | Why Would Anyone Duplicate Data on Purpose? | Understand performance and design trade-offs. |
| 7 | Index | Why Are Database Indexes So Fast? | Understand query optimization. |
| 8 | B-Tree Index | Why Do Databases Love Trees? | Understand how database indexes work internally. |
| 9 | Composite Index | Why Does Column Order Matter in an Index? | Understand practical query performance. |
| 10 | Query Execution | What Happens When SQL Runs? | Understand database query execution. |
| 11 | Transactions | How Do Databases Prevent Half-Finished Work? | Understand consistency and transaction management. |
| 12 | ACID | The Four Rules of Database Transactions | Understand transaction guarantees. |
| 13 | Atomicity | All or Nothing: The Atomicity Rule | Understand the all-or-nothing transaction guarantee. |
| 14 | Isolation | Why Can Two Queries See Different Data? | Understand concurrent transaction behavior. |
| 15 | Isolation Levels | How Much Should Transactions See? | Understand database isolation guarantees. |
| 16 | Transaction Anomalies | Three Ways Transactions Can See Inconsistent Data | Understand dirty reads, non-repeatable reads and phantom reads. |
| 17 | Locking | How Do Databases Stop Two Writes Colliding? | Understand database concurrency control. |
| 18 | Deadlock | When Two Database Transactions Wait Forever | Understand database-specific deadlocks. |
| 19 | MVCC | How Do Databases Let Reads and Writes Coexist? | Understand modern database concurrency. |
| 20 | Replication | Why Do Databases Have Copies? | Understand availability and read scaling. |
| 21 | Replication Lag | Why Did Your Database Just Lie to You? | Understand eventual consistency and stale reads. |
| 22 | Partitioning | Why Split One Huge Table? | Understand database scalability. |
| 23 | Sharding | Why Isnâ€™t One Database Enough? | Understand distributed database architecture. |
| 24 | SQL NULL | NULL Isnâ€™t Zero: Understanding SQL NULL | Avoid common SQL mistakes. |
| 25 | Connection Pool | Why Doesnâ€™t Your App Open a DB Connection Every Time? | Understand backend database performance. |
| 26 | N+1 Query | How Did One Query Become 101? |  |