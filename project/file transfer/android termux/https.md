```bash
cat > ~/start_server1.sh << 'EOF'
#!/data/data/com.termux/files/usr/bin/bash

cd ~/lanvan
sleep 0.5  # Short delay for safety

PORT=5001

# Kill old server if port is already used
PID=$(lsof -t -i:$PORT)
if [ ! -z "$PID" ]; then
    kill -9 $PID
    sleep 1
fi

# Start server with unbuffered output and suppressed warnings
PYTHONWARNINGS=ignore python -u run.py https | tee /data/data/com.termux/files/usr/tmp/lanvan_https_log.txt | while read -r line; do
    echo "$line"

    if echo "$line" | grep -q "LAN IP:"; then
        # Extract HTTPS LAN URL
        LAN_URL=$(echo "$line" | grep -oE 'https://[0-9]+\.[0-9]+\.[0-9]+\.[0-9]+:[0-9]+')

        # Fallback for bad IP
        if echo "$LAN_URL" | grep -qE '192\.0\.0\.'; then
            FINAL_URL="https://127.0.0.1:$PORT"
        else
            FINAL_URL="$LAN_URL"
        fi

        echo -n "$FINAL_URL" | termux-clipboard-set
        am start -a android.intent.action.VIEW -d "$FINAL_URL" com.android.chrome
        break
    fi
done
EOF

chmod +x ~/start_server1.sh
```
***
```bash
#!/data/data/com.termux/files/usr/bin/bash

cd ~/lanvan
sleep 0.5  # Short delay for safety

PORT=5001

# Kill old server if port is already used
PID=$(lsof -t -i:$PORT)
if [ ! -z "$PID" ]; then
    kill -9 $PID
    sleep 1
fi

# Start server with unbuffered output and suppressed warnings
PYTHONWARNINGS=ignore python -u run.py https | tee /data/data/com.termux/files/usr/tmp/lanvan_https_log.txt | while read -r line; do
    echo "$line"

    if echo "$line" | grep -q "LAN IP:"; then
        # Extract HTTPS LAN URL
        LAN_URL=$(echo "$line" | grep -oE 'https://[0-9]+\.[0-9]+\.[0-9]+\.[0-9]+:[0-9]+')

        # Fallback for bad IP
        if echo "$LAN_URL" | grep -qE '192\.0\.0\.'; then
            FINAL_URL="https://127.0.0.1:$PORT"
        else
            FINAL_URL="$LAN_URL"
        fi

        echo -n "$FINAL_URL" | termux-clipboard-set
        am start -a android.intent.action.VIEW -d "$FINAL_URL" com.android.chrome
        break
    fi
done

```