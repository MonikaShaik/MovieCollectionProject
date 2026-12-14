const loadMovies=()=>fetch("data/movies.json").then(r=>r.json());
const tagClass=s=>s==="Watched"?"w":s==="Want to watch"?"q":"";
