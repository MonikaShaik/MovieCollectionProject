loadMovies().then(movies=>{
  const watched=movies.filter(m=>m.status==="Watched").length;
  document.getElementById("total").textContent=`${movies.length} films`;
  document.getElementById("watched").textContent=`${watched} watched`;
  document.getElementById("discover").textContent=`${movies.length-watched} still to discover`;
});
