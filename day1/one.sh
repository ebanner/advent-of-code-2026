sort input | uniq -c | sort -r | awk '{print $2}' | head -n 3 | paste -sd'*' - | bc
