(require '[clojure.string :as str])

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


(defn get-trace [grid [i j]]
  (cond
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
     (some (hash-set (get-in* grid [i (inc j)])) #{\7 \J \-})) \-))


(defn in-degree [grid [i j]]
  (->>
   [(some (hash-set (get-in* grid [(dec i) j])) #{\. \7 \F \|})
    (some (hash-set (get-in* grid [i (inc j)])) #{\. \7 \J \-})
    (some (hash-set (get-in* grid [(inc i) j])) #{\. \J \L \|})
    (some (hash-set (get-in* grid [i (dec j)])) #{\. \F \L \-})]
   (filter some?)
   (count)))


(defn trace? [grid [i j]]
  (some (hash-set (get-in grid [i j])) #{\F \L \J \7}))


(defn step [grid]
  (let [N (-> grid count)
        M (-> grid first count)]
   (->>
    (for [i (range N)]
      (for [j (range M)]
        (cond
          (some (hash-set (get-in* grid [i j])) #{\| \- \F \J \L \7}) (get-in grid [i j])

          (and
           (some (hash-set (get-in* grid [(dec i) j])) #{\7 \F \|})
           (some (hash-set (get-in* grid [i (inc j)])) #{\7 \J \-})) (get-trace grid [i j])
          (and
           (some (hash-set (get-in* grid [i (inc j)])) #{\7 \J \-})
           (some (hash-set (get-in* grid [(inc i) j])) #{\J \L \|})) (get-trace grid [i j])
          (and
           (some (hash-set (get-in* grid [(inc i) j])) #{\J \L \|})
           (some (hash-set (get-in* grid [i (dec j)])) #{\F \L \-})) (get-trace grid [i j])
          (and
           (some (hash-set (get-in* grid [i (dec j)])) #{\F \L \-})
           (some (hash-set (get-in* grid [(dec i) j])) #{\7 \F \|})) (get-trace grid [i j])
          (and
           (some (hash-set (get-in* grid [(dec i) j])) #{\F \| \7})
           (some (hash-set (get-in* grid [(inc i) j])) #{\J \L \|})) (get-trace grid [i j])
          (and
           (some (hash-set (get-in* grid [i (dec j)])) #{\F \L \-})
           (some (hash-set (get-in* grid [i (inc j)])) #{\7 \J \-})) (get-trace grid [i j])

          (= (in-degree grid [i j]) 2) (infer-trace grid [i j])

          :else (get-in grid [i j]))))

    (mapv vec))))


(defn get-grid []
  (def lines (str/split-lines (slurp "input")))
  (def line (first lines))

  (-> (for [line lines] (vec line)) vec))


(defn -main []
  (loop [grid (get-grid)]
    (let [grid' (step grid)]
      (if (= grid grid')
        grid
        (recur grid')))))


(-main)
