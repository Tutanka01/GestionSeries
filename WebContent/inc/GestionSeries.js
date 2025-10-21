/**
 * Gestion interactive des séries, saisons et épisodes
 */

// --- Formulaires avec prompt ---
function askSerieName() {
    var retour = prompt("Nouvelle série", "");
    if (retour == null || retour == "") return false;
    document.getElementById("nomNvlleSerie").value = retour;
    return true;
}

function askSaisonTitle(serieId) { 
	var titre = prompt("titre saison pour '" + serieId +"'",""); 
	if (titre == null || titre == "") { return false; 
		// empêche l’envoi du formulaire si vide 
		} 
		document.getElementById(serieId).value = titre;
		 return true; // autorise le submit 
	}

function askEpisodeName(serie, saison) {
    var retour = prompt("Nouvel épisode pour '" + serie + "' Saison " + saison, "");
    if (retour == null || retour == "") return false;
    document.getElementById(serie + saison).value = retour;
    return true;
}

// --- Toggle dossier série ---
function toggleFolder(id) {
    const content = document.getElementById("content_" + id);
    const icon = document.getElementById("icon_" + id);
    if (content.style.display === "none" || !content.style.display) {
        content.style.display = "block";
        icon.classList.replace("fa-folder", "fa-folder-open");
    } else {
        content.style.display = "none";
        icon.classList.replace("fa-folder-open", "fa-folder");
    }
}

// --- Masquer / afficher les saisons et épisodes ---
function masquer(serie) {
    var lignes = document.getElementsByClassName(serie + "_saison");
    for (var i = 0; i < lignes.length; i++) lignes[i].style.display = "none";
    var bt = document.getElementById(serie + "_bt");
    bt.title = "Afficher le contenu de la série";
    bt.onclick = function() { afficher(serie); };
    document.getElementById(serie + "_img").src = "./img/Down.png";
}

function afficher(serie) {
    var lignes = document.getElementsByClassName(serie + "_saison");
    for (var i = 0; i < lignes.length; i++) lignes[i].style.display = "table-row";
    var bt = document.getElementById(serie + "_bt");
    bt.title = "Masquer le contenu de la série";
    bt.onclick = function() { masquer(serie); };
    document.getElementById(serie + "_img").src = "./img/Up.png";
}

function masquerSaison(saisonId) {
    var lignes = document.getElementsByClassName(saisonId + "_ep");
    for (var i = 0; i < lignes.length; i++) lignes[i].style.display = "none";
    var bt = document.getElementById(saisonId + "_bt");
    bt.title = "Afficher le contenu de la saison";
    bt.onclick = function() { afficherSaison(saisonId); };
    document.getElementById(saisonId + "_img").src = "./img/Down.png";
}

function afficherSaison(saisonId) {
    var lignes = document.getElementsByClassName(saisonId + "_ep");
    for (var i = 0; i < lignes.length; i++) lignes[i].style.display = "table-row";
    var bt = document.getElementById(saisonId + "_bt");
    bt.title = "Masquer le contenu de la saison";
    bt.onclick = function() { masquerSaison(saisonId); };
    document.getElementById(saisonId + "_img").src = "./img/Up.png";
}
