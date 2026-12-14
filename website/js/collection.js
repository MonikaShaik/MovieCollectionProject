const PAGE_SIZE=8;
const grid=document.getElementById("grid"),count=document.getElementById("count"),more=document.getElementById("more");
let movies=[],shown=0;

const card=m=>`
  <li class="movie">
    <h3>${m.title}</h3>
    <span>${m.year}</span>
    <small>Director</small><b>${m.director}</b>
    <span class="tag ${tagClass(m.status)}">${m.status}</span>
    <a class="link" href="movie.html?id=${m.id}">View details <span aria-hidden="true">&rarr;</span></a>
  </li>`;

function showMore(){
  grid.insertAdjacentHTML("beforeend",movies.slice(shown,shown+PAGE_SIZE).map(card).join(""));
  shown=Math.min(shown+PAGE_SIZE,movies.length);
  count.textContent=`Showing ${shown} of ${movies.length} movies`;
  document.getElementById("collection-count").textContent=`The collection / ${movies.length} movies`;
  more.hidden=shown>=movies.length;
}

more.onclick=showMore;
loadMovies().then(data=>{movies=data;showMore()});
