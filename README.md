# VoteSync: Online Voting System Using Client-Server Socket Programming

A simple online voting system written in Java using TCP sockets. It was made for the Computer Networks (24CSE153) activity at BNMIT.

The **client** sends a voter's ID and age to the **server**. The server checks the details against a text file and replies whether the voter is eligible. An eligible voter can then cast a vote, which the server records.

## Files

| File | Purpose |
|---|---|
| `Server.java` | Server. Listens on port 5003, checks eligibility and records votes |
| `Client.java` | Client. Connects to the server on port 5003 and talks to the user |
| `voters.txt` | Register data, one person per line in the format `ID,Name,Age` |
| `votes.txt` | Created automatically by the server when the first vote is cast |
| `VoteSync_Activity_Report.docx` | Activity report |

## How it works

1. The client sends the Registration ID and age to the server.
2. The server looks up the ID in `voters.txt` and checks the age against the age stored for that voter. It replies with one of:
   - `ELIGIBLE`: the ID is registered, the age matches the register, the age is 18 or above, and the voter has not voted yet
   - `NOT ELIGIBLE`: the age is not a number, the ID is not found, the age does not match the register, the age is under 18, or the voter has already voted
3. If the voter is eligible, the client asks for a candidate name and the server saves the vote in `votes.txt`.

## Requirements

- Java JDK 17 or later

## How to run

1. Put `Server.java`, `Client.java` and `voters.txt` in one folder.
2. Open a terminal in that folder and compile:
   ```
   javac Server.java Client.java
   ```
3. Start the server in the first terminal:
   ```
   java Server
   ```
   It prints `SERVER waiting for the CLIENT....`
4. Open a second terminal in the same folder and start the client:
   ```
   java Client
   ```
5. Enter a Registration ID and age when asked. Run the client again for each new voter. Press `Ctrl+C` in the server terminal to stop it.

## Sample voters

| Registration ID | Name | Age |
|---|---|---|
| 101 | Rahul | 21 |
| 102 | Priya | 19 |
| 103 | Ankit | 17 |
| 104 | Sneha | 25 |
| 105 | Karan | 18 |
| 106 | Meena | 16 |

## Example run

```
client online
Enter Registration ID: 101
Enter Age: 21
ELIGIBLE: Welcome Rahul! You can vote.
Candidates: 1. Alpha   2. Beta   3. Gamma
Enter candidate name: Alpha
Vote recorded for Alpha. Thank you!
```

Other replies:

```
NOT ELIGIBLE: Rahul, you have already voted.                      (ID 101 again)
NOT ELIGIBLE: Age does not match the register for ID 102.       (ID 102, age 15)
NOT ELIGIBLE: Registration ID 999 not found in the register.               (ID 999)
NOT ELIGIBLE: Ankit, you must be 18 or above to vote.             (ID 103, age 17)
```

## Notes

- The server handles one client at a time.
- The client and server both use port **5003** and the local address `127.0.0.1`.
