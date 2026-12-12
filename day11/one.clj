(require '[clojure.string :as str])

(defn parse [line]
  (let [tokens (str/split line #" ")
        [_ eq x op1 y if _ op2 z] tokens]
    (cond
      (and
       (some #{"+"} tokens)
       (some #{"if"} tokens)) #(if ((resolve (symbol op2)) % (parse-long z)) (+ % (parse-long y)) %)
      (and
       (some #{"-"} tokens)
       (some #{"if"} tokens)) #(if ((resolve (symbol op2)) % (parse-long z)) (- (parse-long x) %) %)
      (some #{"+"} tokens) #(+ % (parse-long y))
      (some #{"-"} tokens) #(- (parse-long x) %))))

(defn get-instructions []
  (->
   (slurp "input")
   (str/split-lines)
   (->> (map parse))))

(defn -main []
  (let [instructions (get-instructions)]
    (reduce #(%2 %1) 2026 instructions)))

(-main)
