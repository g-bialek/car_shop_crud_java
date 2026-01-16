window.onload = () =>{
    getUUID()
}

var uuid
var galleryPhotos = []

function getUUID(){
    var url_string = window.location;
    var url = new URL(url_string);
    var name = url.searchParams.get("uuid");
    console.log(name)
    uuid = name

    const body = JSON.stringify({uuid:uuid})

    fetch("/getPhotos", { method: "post", body })
        .then(response => response.json())
        .then(data => {
            alert(data)            
            data.forEach(path=>{
                galleryPhotos.push(path)
            })
            createPhotosInGallery()
        })
        .catch(error => console.log(error)) // ew błąd
}  

const createPhotosInGallery = () =>{
    document.getElementById("gallery").innerHTML = ""
    galleryPhotos.forEach(path =>{
        document.getElementById("gallery").innerHTML += `<div class="image_upload_gallery"><img src="/thumb?path=${path}" alt="auto" width="300px" height="100px"/></div>`
    })
}

