(require '[clojure.string :as str])


(defn get-grid []
  (let [lines (str/split-lines (slurp "input"))
        line (first lines)]
    (-> (for [line lines] (vec line)) vec)))


(defn get-in* [grid [i j]]
  (let [N (-> grid count)
        M (-> grid first count)]
   (and
    (< -1 i N)
    (< -1 j M)
    (get-in grid [i j]))))


(defn get-neighbors [grid [i j]]
  [(get-in* grid [(dec i) j])
   (get-in* grid [i (dec j)]) (get-in* grid [i (inc j)])
   (get-in* grid [(inc i) j])])


(defn infer-trace [grid [i j]]
 (cond
   (and
    (some (hash-set (get-in* grid [(dec i) j])) #{\. \7 \F \|})
    (some (hash-set (get-in* grid [i (inc j)])) #{\. \7 \J \-})) \L
   (and
    (some (hash-set (get-in* grid [i (inc j)])) #{\. \7 \J \-})
    (some (hash-set (get-in* grid [(inc i) j])) #{\. \J \L \|})) \F
   (and
    (some (hash-set (get-in* grid [(inc i) j])) #{\. \J \L \|})
    (some (hash-set (get-in* grid [i (dec j)])) #{\. \F \L \-})) \7
   (and
    (some (hash-set (get-in* grid [i (dec j)])) #{\. \F \L \-})
    (some (hash-set (get-in* grid [(dec i) j])) #{\. \7 \F \|})) \J
   (and
    (some (hash-set (get-in* grid [(dec i) j])) #{\. \F \| \7})
    (some (hash-set (get-in* grid [(inc i) j])) #{\. \J \L \|})) \|
   (and
    (some (hash-set (get-in* grid [i (dec j)])) #{\. \F \L \-})
    (some (hash-set (get-in* grid [i (inc j)])) #{\. \7 \J \-})) \-))


(defn in-degree [grid [i j]]
  (->>
   [(some (hash-set (get-in* grid [(dec i) j])) #{\. \7 \F \|})
    (some (hash-set (get-in* grid [i (inc j)])) #{\. \7 \J \-})
    (some (hash-set (get-in* grid [(inc i) j])) #{\. \J \L \|})
    (some (hash-set (get-in* grid [i (dec j)])) #{\. \F \L \-})]

   (filter some?)
   (count)))


(defn step [grid]
  (let [N (-> grid count)
        M (-> grid first count)]
   (->>
    (for [i (range N)]
      (for [j (range M)]
        (cond
          (not= (get-in grid [i j]) \.) (get-in grid [i j])

          (and
           (some (hash-set (get-in* grid [(dec i) j])) #{\7 \F \|})
           (some (hash-set (get-in* grid [i (inc j)])) #{\7 \J \-})) \L
          (and
           (some (hash-set (get-in* grid [i (inc j)])) #{\7 \J \-})
           (some (hash-set (get-in* grid [(inc i) j])) #{\J \L \|})) \F
          (and
           (some (hash-set (get-in* grid [(inc i) j])) #{\J \L \|})
           (some (hash-set (get-in* grid [i (dec j)])) #{\F \L \-})) \7
          (and
           (some (hash-set (get-in* grid [i (dec j)])) #{\F \L \-})
           (some (hash-set (get-in* grid [(dec i) j])) #{\7 \F \|})) \J
          (and
           (some (hash-set (get-in* grid [(dec i) j])) #{\F \| \7})
           (some (hash-set (get-in* grid [(inc i) j])) #{\J \L \|})) \|
          (and
           (some (hash-set (get-in* grid [i (dec j)])) #{\F \L \-})
           (some (hash-set (get-in* grid [i (inc j)])) #{\7 \J \-})) \-

          (= (in-degree grid [i j]) 2) (infer-trace grid [i j])

          :else (get-in grid [i j]))))

    (mapv vec))))


(defn -main []
  (let [grid
        (loop [grid (get-grid)]
          (let [grid' (step grid)]
            (if (= grid grid')
              grid
              (recur grid'))))

        [N M] [(-> grid count) (-> grid first count)]

        base-times (for [i (range N)]
                     (for [j (range M)] (+ 1 i (* j 1000))))

        position-factors (for [row grid]
                           (for [elem row]
                             ({\| 2 \- 3 \F 5 \7 7 \L 11 \J 13} elem 0)))]
    (->>
     (map #(map * %1 %2) base-times position-factors)
     (apply concat)
     (reduce +))))


(-main)
