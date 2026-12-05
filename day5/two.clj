(require '[clojure.string :as str]
         '[clojure.set :as set])

(defmacro reduce* [coll init f]
  `(reduce ~f ~init ~coll))


(defn parse [token]
  (let [s (subs token 1 (dec (count token)))]
    (cond
      (= s "bksp") [:bksp]
      (= s "oct") [:oct]
      (str/includes? s "->") (->
                              (conj
                               (map parse-long (str/split s #"->"))
                               :->)
                              vec)
      (str/starts-with? s "/") [:/ (parse-long (subs s 1))]
      (str/starts-with? s "*") [:* (parse-long (subs s 1))]
      :else [:append (parse-long s)])))


(defn get-buttons []
  (let [line (slurp "input")
        tokens (str/split line #" ")]
    (map parse tokens)))


(defn press [[label a b] value]
  (case label
    :append (-> value (str a) parse-long)
    :* (* value a)
    :/ (quot value a)
    :-> (-> value str (cons (map str [a b])) (->> (apply str/replace)) parse-long)
    :oct (-> (Long/toString value 8) parse-long)
    :bksp (quot value 10)))


(defn get-frontier [buttons values]
  (->>
   (for [value values]
     (into #{} (map #(press %1 value)) buttons))
   (apply set/union)
   (set/union values)
   (filter #(< %1 10000))
   (set)))


(defn expand [buttons values]
  (let [frontier (get-frontier buttons values)]
    (if (= frontier values)
      values
      (expand buttons frontier))))


(defn -main []
  (let [buttons (get-buttons)]
    (apply +
      (expand buttons #{0}))))
