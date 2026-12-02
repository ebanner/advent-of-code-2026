sort input | uniq -c | sort -r | awk '{print $2}' | tail -n 3 | paste -sd'*' - | bc
