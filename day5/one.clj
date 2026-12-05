(require '[clojure.string :as str])

(defn parse [token]
  (def s (subs token 1 (dec (count token))))

  (cond
    (= s "bksp") :bksp
    (= s "oct") :oct
    (str/includes? s "->") (->
                            (conj
                             (map parse-long (str/split s #"->"))
                             :->)
                            vec)
    (str/starts-with? s "/") [:/ (parse-long (subs s 1))]
    (str/starts-with? s "*") [:* (parse-long (subs s 1))]
    :else (parse-long s)))

(defn -main []
  (def line (slurp "input"))
  (def tokens (str/split line #" "))
  (map parse tokens))

(-main)
