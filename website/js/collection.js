loadMovies().then(movies=>{
  document.getElementById("count").textContent=`Showing all ${movies.length} movies`;
  document.getElementById("grid").innerHTML=movies.map(m=>`
    <li class="movie">
      <h3>${m.title}</h3>
      <span>${m.year}</span>
      <small>Director</small><b>${m.director}</b>
      <span class="tag ${tagClass(m.status)}">${m.status}</span>
      <a class="link" href="movie.html?id=${m.id}">View details <span aria-hidden="true">&rarr;</span></a>
    </li>`).join("");
});
