(function(){
const page=document.body.dataset.page;
const links=[
    ["index.html","Home","home"],
    ["about.html","About","about"],
    ["collection.html","Collection","collection"],
    ["contact.html","Contact","contact"]
];
const cur=page==="movie"?"collection":page;
const li=(f)=>links.map(l=>`<li><a href="${l[0]}"${l[2]===cur&&!f?' aria-current="page"':''}>${l[1]}</a></li>`).join("");
document.body.insertAdjacentHTML("afterbegin",`<a class="skip" href="#main">Skip to content</a><header class="site"><div class="wrap"><a class="logo" href="index.html">FilmBox</a><button class="menu-btn" aria-label="Toggle menu" aria-expanded="false" aria-controls="nav">&#9776;</button><nav id="nav" aria-label="Main"><ul>${li()}</ul></nav></div></header>`);
document.body.insertAdjacentHTML("beforeend",`<footer class="site"><div class="wrap"><div><a class="logo" href="index.html">FilmBox</a><p>Your films. In one place.</p><p style="margin-top:24px">A VIA University College software engineering project.<br>Companion website for the FilmBox Java desktop application.</p></div><nav aria-label="Footer"><ul>${li(1)}</ul></nav></div></footer>`);
const b=document.querySelector(".menu-btn"),n=document.getElementById("nav");
b.onclick=()=>{const o=n.classList.toggle("open");b.setAttribute("aria-expanded",o)};
})();
