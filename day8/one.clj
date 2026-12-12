(def seed "abcde")
(def password-start 60)
(def password-length 8)

(->
 (loop [seed (-> seed seq vec)
        step 1]
   (if (> (count seed) (+ password-start password-length))
     seed
     (let* [offset' (dec step)
            length step
            chunk (subvec seed offset' (+ offset' length))]
       (recur (into seed (reverse chunk))
              (inc step)))))

 (subvec (dec password-start) (+ (dec password-start) password-length))
 (->> (apply str)))
