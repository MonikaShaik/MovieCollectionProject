loadMovies().then(movies=>{
  const watched=movies.filter(m=>m.status==="Watched").length;
  document.getElementById("total").textContent=`${movies.length} films`;
  document.getElementById("watched").textContent=`${watched} watched`;
  document.getElementById("discover").textContent=`${movies.length-watched} still to discover`;

  const shelf=document.getElementById("shelf-grid");
  movies.slice(0,2).forEach(movie=>{
    const card=document.createElement("div");
    card.className="mini";

    const title=document.createElement("h3");
    title.textContent=movie.title;
    card.appendChild(title);
    card.appendChild(document.createTextNode(String(movie.year)));
    card.appendChild(document.createElement("br"));
    card.appendChild(document.createTextNode("Directed by"));
    card.appendChild(document.createElement("br"));
    card.appendChild(document.createTextNode(movie.director));

    const status=document.createElement("small");
    status.textContent=movie.status;
    card.appendChild(status);
    shelf.appendChild(card);
  });
});
