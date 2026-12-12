(require '[clojure.string :as str])

(defn parse [line]
  (let [tokens (str/split line #" ")]
    (cond
      (some #{"at"} tokens) [(-> tokens first keyword)
                             [:at (-> tokens last (str/split #",") (->> (map parse-long)))]]
      (some #{"from"} tokens) [(-> tokens first keyword)
                               [:from
                                (-> tokens (nth 2) (str/split #",") (->> (map parse-long)))
                                (-> tokens last keyword)]]
      (some #{"between"} tokens) [(-> tokens first keyword)
                                  [:between
                                   (list (-> tokens (nth 3) keyword)
                                         (-> tokens last keyword))]])))
(defn get-instructions []
  (->
   (slurp "input")
   (str/split-lines)
   (->> (map parse))
   (->> (into {}))))

(defn -main []
  (let [instructions (get-instructions)]
    (->>
     (letfn [(get' [location]
               (let [[directive [x y] dest] (instructions location)]
                 (case directive
                   :at [x y]
                   :from (mapv + (get' dest) [x y])
                   :between (mapv / (mapv + (get' x) (get' y)) (repeat 2)))))]
       (get' :SHOVEL))
     (str/join ","))))

(-main)
