async function loadJSON(path){
  const res=await fetch(path);
  if(!res.ok) throw new Error(`Could not load ${path} (${res.status})`);
  return res.json();
}
// Gives every movie a numeric id. Movies that already have one keep it;
// movies without one get the next free number.
async function loadMovies(){
  const movies=await loadJSON("data/movies.json");
  let next=Math.max(0,...movies.map(m=>Number(m.id)||0))+1;
  movies.forEach(m=>{ if(!Number(m.id)) m.id=next++; else m.id=Number(m.id); });
  return movies;
}
const loadGenres=()=>loadJSON("data/genres.json");
const tagClass=s=>s==="Watched"?"w":s==="Want to watch"?"q":"";
