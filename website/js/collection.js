const q=document.getElementById("q"),g=document.getElementById("genre"),s=document.getElementById("status"),out=document.getElementById("grid"),cnt=document.getElementById("count");
[...new Set(MOVIES.flatMap(m=>m.genres))].sort().forEach(x=>g.add(new Option(x,x)));
function render(){
const t=q.value.trim().toLowerCase();
const r=MOVIES.filter(m=>(!t||[m.title,m.director,...m.genres].some(v=>v.toLowerCase().includes(t)))&&(!g.value||m.genres.includes(g.value))&&(!s.value||m.status===s.value));
cnt.textContent=r.length===MOVIES.length?`Showing all ${r.length} movies`:`Showing ${r.length} of ${MOVIES.length} movies`;
out.innerHTML=r.length?r.map(m=>`<li class="movie"><h3>${m.title}</h3><span>${m.year}</span><small>Director</small><b>${m.director}</b><span class="tag ${tagClass(m.status)}">${m.status}</span><a class="link" href="movie.html?id=${m.id}">View details <span aria-hidden="true">&rarr;</span></a></li>`).join(""):'<li class="empty" style="grid-column:1/-1">No movies match your search.</li>';
}
[q,g,s].forEach(e=>e.addEventListener("input",render));render();
