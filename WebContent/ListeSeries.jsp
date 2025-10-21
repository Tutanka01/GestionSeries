<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>


<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Mes Séries</title>

<!-- Import Font Awesome pour les icônes -->
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

<!-- CSS principal -->
<!-- Lien vers ton CSS -->
    <link rel="stylesheet" type="text/css" href="inc/style.css">
    <script type="text/javascript" src="inc/GestionSeries.js"></script>


</head>

<body>
<h1>📺 Mes Séries</h1>

<!-- 🔢 Statistiques globales -->
<div class="stats-bar">
  <div class="stat"><i class="fa-solid fa-film"></i> Séries : <b>${fn:length(series)}</b></div>
  <div class="stat"><i class="fa-solid fa-clapperboard"></i> Saisons : <b>${totalSaisons}</b></div>
  <div class="stat"><i class="fa-solid fa-play"></i> Épisodes : <b>${totalEpisodes}</b></div>
</div>

<div class="table-container">
  <c:forEach var="serie" items="${series}">
    <!-- Dossier série -->
    <div class="folder" onclick="toggleFolder('${serie.id}')">
      <span>
        <i id="icon_${serie.id}" class="fa-solid fa-folder"></i> ${serie.nom}
      </span>
      <span>
        <!-- Ajouter une saison -->
        <form method="post" action="./creerSaison" onsubmit="return askSaisonTitle(${serie.id})">
		  <input type="hidden" name="serieId" value="${serie.id}" />
		  <input type="hidden" id="${serie.id}" name="titreSaison" />
		  <button class="btn" type="submit" title="Ajouter une saison">
		    <i class="fa-solid fa-plus"></i>
		  </button>
		</form>
        </form>
        <button class="btn" title="Supprimer la série">
          <i class="fa-solid fa-trash"></i>
        </button>
      </span>
    </div>

    <!-- Contenu série (saisons) -->
    <div id="content_${serie.id}" class="subcontent" style="display:block">
      <c:forEach var="saison" items="${serie.saisons}">
        <div class="saison">
          <strong>🎞️ Saison ${saison.numero}</strong>

          <!-- Ajouter un épisode -->
          <form method="post" action="./creerEpisode" 
                onsubmit="return askEpisodeName('${serie.id}',${saison.id})">
            <input type="hidden" name="serie" value="${serie.id}" />
            <input type="hidden" name="saison" value="${saison.id}" />
            <input type="hidden" name="nomEpisode" id="${serie.id}${saison.id}" />
            <button class="btn" type="submit" title="Ajouter un épisode">
              <i class="fa-solid fa-plus"></i>
            </button>
          </form>
        </div>

        <!-- Liste des épisodes -->
        <c:forEach var="episode" items="${saison.episodes}">
          <div class="episode">
            🎬 ${episode.titre} 
            <span class="${episode.vu ? 'vu' : 'non-vu'}">
              (${episode.vu ? 'Vu' : 'Non vu'})
            </span>

            <form method="post" action="./etat">
              <input type="hidden" name="serie" value="${serie.id}" /> 
              <input type="hidden" name="saison" value="${saison.id}" />
              <input type="hidden" name="episode" value="${episode.id}" />
              <button class="btn" type="submit" title="Changer d’état">
                <i class="fa-solid fa-eye"></i>
              </button>
            </form>

            <form method="post" action="./supprimerEpisode"
                  onsubmit="return confirm('Supprimer l’épisode ${episode.titre}?');">
              <input type="hidden" name="serie" value="${serie.id}" /> 
              <input type="hidden" name="saison" value="${saison.id}" />
              <input type="hidden" name="episode" value="${episode.id}" />
              <button class="btn" type="submit" title="Supprimer l’épisode">
                <i class="fa-solid fa-trash"></i>
              </button>
            </form>
          </div>
        </c:forEach>
      </c:forEach>
    </div>
  </c:forEach>
</div>


</body>
</html>
