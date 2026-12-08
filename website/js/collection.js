const q=document.getElementById("q"),g=document.getElementById("genre"),s=document.getElementById("status"),out=document.getElementById("grid"),cnt=document.getElementById("count");
let MOVIES=[];
function render(){
  const t=q.value.trim().toLowerCase();
  const searching=t.length>=2;
  const r=MOVIES.filter(m=>(!searching||[m.title,m.director,...m.genres].some(v=>v.toLowerCase().includes(t)))&&(!g.value||m.genres.includes(g.value))&&(!s.value||m.status===s.value));
  cnt.textContent=r.length===MOVIES.length?`Showing all ${r.length} movies`:`Showing ${r.length} of ${MOVIES.length} movies`;
  out.innerHTML=r.length?r.map(m=>`<li class="movie"><h3>${m.title}</h3><span>${m.year}</span><small>Director</small><b>${m.director}</b><span class="tag ${tagClass(m.status)}">${m.status}</span><a class="link" href="movie.html?id=${m.id}">View details <span aria-hidden="true">&rarr;</span></a></li>`).join(""):'<li class="empty" style="grid-column:1/-1">No movies match your search.</li>';
}
async function init(){
  try{
    const [movies,genres]=await Promise.all([loadMovies(),loadGenres()]);
    MOVIES=movies;
    genres.forEach(x=>g.add(new Option(x,x)));
    [q,g,s].forEach(e=>e.addEventListener("input",render));
    render();
  }catch(err){
    console.error(err);
    cnt.textContent="";
    out.innerHTML='<li class="empty" style="grid-column:1/-1">The collection could not be loaded. Run the site from a web server (not by opening the file directly).</li>';
  }
}
init();
