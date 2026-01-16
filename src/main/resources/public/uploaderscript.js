window.onload = () =>{
    getUUID()
    console.log("test")
}

var uuid = ""
let backPhotos = []

function getUUID(){
    var url_string = window.location;
    var url = new URL(url_string);
    var name = url.searchParams.get("uuid");
    console.log(name)
    uuid = name
}  

document.querySelector("html").ondragover = function (e) {
    console.log("dragover nad dokumentem html")
    e.preventDefault(); // usuwa domyślne zachowanie strony po wykonaniu zdarzenia, warto zakomentować i sprawdzić
    e.stopPropagation(); // zatrzymuje dalszą propagację zdarzenia, warto zakomentować i sprawdzić
}

document.querySelector("html").ondrop = function (e) {
    console.log("drop na dokumencie html")
    e.preventDefault();
    e.stopPropagation();
}

document.querySelector("#dropField").ondragenter = function (e) {
    console.log("drag enter na divie")
    e.stopPropagation();
    e.preventDefault();
}

document.querySelector("#dropField").ondragover = function (e) {
    console.log("drag over na divie")
    e.stopPropagation();
    e.preventDefault();
}

document.querySelector("#dropField").ondragleave = function (e) {
    console.log("dragleave na divie")
    e.stopPropagation();
    e.preventDefault();

}

document.querySelector("#dropField").ondrop = function (e) {

    console.log("drop na divie")
    e.stopPropagation();
    e.preventDefault();

    const files = e.dataTransfer.files;
    console.log(files)

    // teraz utwórz obiekt FormData zastępujący formularz
    // oraz dodaj do niego po kolei wszystkie pliki z powyższej listy files
    // na koniec użyj fetcha do uploadu plików

   const fd = new FormData();

   console.log(files.length)
   for (let i = 0; i < files.length; i++) {
      fd.append('file', files[i]);
   }

   console.log(fd)
   console.log(fd.length)

   // teraz fetch

   const body = fd
   

    fetch("/upload", { method: "post", body })
        .then(response => response.json())
        .then(data => {
            alert(data)
            document.getElementById("infoP").style.display = "none"                   
            data.forEach(path=>{
                backPhotos.push(path)
            })
            createPhotosInDiv()
        })
        .catch(error => console.log(error)) // ew błąd

}

const createPhotosInDiv = () =>{
    document.getElementById("dropField").innerHTML = ""
    backPhotos.forEach(path =>{
        document.getElementById("dropField").innerHTML += `<div class="image_upload"><img src="/thumb?path=${path}" alt="auto" width="100px" height="100px"/><div id="del_btn" onclick="deletePhotoFromField('${path}')"><p>X</p></div></div>`
    })
}

const deletePhotoFromField = (photoPath) =>{
    const backPhotosNew = backPhotos.filter(item=>item!==photoPath)
    backPhotos = backPhotosNew
    console.log(backPhotos)
    if(backPhotos.length == 0){
        document.getElementById("infoP").style.display = "block"
    }
    createPhotosInDiv()
}

document.getElementById("savePhotoBtn").addEventListener("click", function(){
    const body = JSON.stringify({data:backPhotos, uuid: uuid})
    fetch("/save", { method: "post", body })
        .then(response => response.text())
        .then(data => {
            alert(data)
        })
        .catch(error => console.log(error))

    
})