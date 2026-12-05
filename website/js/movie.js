const el=document.getElementById("detail");
async function init(){
  try{
    const movies=await loadMovies();
    const id=Number(new URLSearchParams(location.search).get("id"));
    const m=movies.find(x=>x.id===id);
    if(!m){el.innerHTML='<h1>Movie not found</h1><p class="lead">That title is not on the shelf.</p>';return}
    document.title=`${m.title} – FilmBox`;
    el.innerHTML=`<h1>${m.title}</h1><p style="margin:24px 0 36px"><span class="tag ${tagClass(m.status)}">${m.status}</span></p><h2 style="font-size:1.4rem">The essentials, kept together.</h2><dl class="details"><div><dt>Genre(s)</dt><dd>${m.genres.join(" · ")}</dd></div><div><dt>Release year</dt><dd>${m.year}</dd></div><div><dt>Director</dt><dd>${m.director}</dd></div><div><dt>Status</dt><dd>${m.status}</dd></div></dl>`;
  }catch(err){
    console.error(err);
    el.innerHTML='<h1>Could not load movie</h1><p class="lead">Run the site from a web server (not by opening the file directly).</p>';
  }
}
init();
