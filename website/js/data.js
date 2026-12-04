const MOVIES=[
{id:"arrival",title:"Arrival",year:2016,director:"Denis Villeneuve",genres:["Science fiction","Drama"],status:"Not Watched"},
{id:"interstellar",title:"Interstellar",year:2014,director:"Christopher Nolan",genres:["Science fiction","Adventure"],status:"Want to watch"},
{id:"budapest",title:"The Grand Budapest Hotel",year:2014,director:"Wes Anderson",genres:["Comedy","Drama"],status:"Watched"},
{id:"little-women",title:"Little Women",year:2019,director:"Greta Gerwig",genres:["Drama","Romance"],status:"Not Watched"},
{id:"truman",title:"The Truman Show",year:1998,director:"Peter Weir",genres:["Comedy","Drama"],status:"Watched"},
{id:"matrix",title:"The Matrix",year:1999,director:"Lana Wachowski & Lilly Wachowski",genres:["Science fiction","Action"],status:"Watched"},
{id:"knives-out",title:"Knives Out",year:2019,director:"Rian Johnson",genres:["Mystery","Comedy"],status:"Want to watch"},
{id:"shawshank",title:"The Shawshank Redemption",year:1994,director:"Frank Darabont",genres:["Drama"],status:"Watched"}];
const tagClass=s=>s==="Watched"?"w":s==="Want to watch"?"q":"";
