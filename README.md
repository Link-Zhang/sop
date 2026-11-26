# sop(Swift Omega Prototype)

## docker

| Server | Docker | Nginx |     V4     |     V6     | HTTP to HTTPS |
|:------:|:------:|:-----:|:----------:|:----------:|:-------------:|
| 31522  |   22   | ✔N/A  |    ✔ssh    |    ✔ssh    |     ✔N/A      |
| 31530  |  3000  | 3001  |  ✔dev-fe   |  ✔dev-fe   |     ✔yes      |
| 31540  |  4000  | 4001  |  ✔dev-be   |  ✔dev-be   |     ✔yes      |
| 31545  |  4533  | 4533  | ✔navidrome | ✔navidrome |     ✔yes      |
| 31554  |  5432  | 5432  |    ✘TBD    |    ✘TBD    |     ✘TBD      |
| 31559  |  5901  | ✔N/A  |    ✔vnc    |    ✔N/A    |     ✔N/A      |
| 31569  |  6901  | ✔N/A  |    ✔N/A    |   ✔novnc   |     ✔N/A      |
| 31580  |  8096  | 8096  | ✔jellyfin  | ✔jellyfin  |     ✔yes      |
| 31584  |  8443  | 8444  |  ✔sop-fe   |  ✔sop-fe   |     ✔yes      |
| 31588  |  8888  | 8889  |  ✔sop-be   |  ✔sop-be   |     ✔yes      |

## chain

nginx less than 1.29.4 , can't support "proxy_http_version 2":
[Client] -- v4+v6 + HTTP/2 over TLS 1.3 --> [Nginx] -- v4/v6 + HTTP/1.1 --> [Server]
