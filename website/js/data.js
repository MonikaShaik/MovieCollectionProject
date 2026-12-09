const loadMovies=()=>fetch("data/movies.json").then(response=>{
  if(!response.ok){
    throw new Error(`Could not load movies: ${response.status} ${response.statusText}`);
  }
  return response.json();
});
const tagClass=s=>s==="Watched"?"w":s==="Want to watch"?"q":"";
