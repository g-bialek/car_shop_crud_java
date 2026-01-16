window.onload = () =>{
    getAllFn()
}

getFn = async() =>{
    console.log("TEST")
    let json = await fetchPostAsync()
    console.log(json)
    document.getElementById("mainTable").innerHTML = ""
    for(let i=0;i<json.length;i++){
        var newCell = `<div class="tableCell">`
        newCell += `<div>${json[i].id}</div>`
        newCell += `<div>${json[i].uuid}</div>`
        newCell += `<div>${json[i].model}</div>`
        newCell += `<div>${json[i].rok}</div>`
        newCell += `<div class="airbagsCell">`
        for(let x=0;x<json[i].airbags.length;x++){
            newCell +=  `<label>${JSON.stringify(json[i].airbags[x].discription)}:${JSON.stringify(json[i].airbags[x].value)}</label>`
        }
        newCell += `</div>`
        newCell += `<div style="background-color:${json[i].kolor}; width:50px; height:50px; border-radius: 10px "></div>`
        newCell += `<div><button id="fakturaBtn${i}" class="btn">Generuj fakturę</button></div>`
        if(json[i].faktura){
            newCell += `<div><a href="/invoice?uuid=${json[i].uuid}">Pobierz fakturę</a></div>`
        }
        newCell += '</div>'
        document.getElementById("mainTable").innerHTML += newCell
    }

    for(let i=0;i<json.length;i++){
        const btn = document.getElementById("fakturaBtn"+i);

        btn.addEventListener('click', function(){

            console.log(json[i].uuid)

            fetchFaktura = async() =>{
                const options = {
                    method: "POST",
                    body: JSON.stringify({uuid: json[i].uuid}),
                };

                let response = await fetch("/invoice", options)

                if (!response.ok){
                    console.log(response)
                    await getAllFn()
                    //return response.status

                }
                else{
                    console.log(response)
                    await getAllFn()
                    //return await response.json() // response.json

                }
            }

            fetchFaktura()
        })
    }
}

getAllFn = async() =>{
    console.log("TEST")
    let json = await fetchPostAsyncAll()
    console.log(json)
    document.getElementById("mainTable").innerHTML = ""
    for(let i=0;i<json.length;i++){
        var newCell = `<div class="tableCell">`
        newCell += `<div>${json[i].id}</div>`
        newCell += `<div>${json[i].uuid}</div>`
        newCell += `<div>${json[i].model}</div>`
        newCell += `<div>${json[i].rok}</div>`
        newCell += `<div class="airbagsCell">`
        for(let x=0;x<json[i].airbags.length;x++){
            newCell +=  `<label>${JSON.stringify(json[i].airbags[x].discription)}:${JSON.stringify(json[i].airbags[x].value)}</label>`
        }
        newCell += `</div>`
        newCell += `<div style="background-color:${json[i].kolor}; width:50px; height:50px; border-radius: 10px "></div>`
        newCell += `<div><button id="fakturaBtn${i}" class="btn">Generuj fakturę</button></div>`
        if(json[i].faktura){
            newCell += `<div><a href="/invoice?uuid=${json[i].uuid}">Pobierz fakturę</a></div>`
        }
        newCell += '</div>'
        document.getElementById("mainTable").innerHTML += newCell
    }

    for(let i=0;i<json.length;i++){
        const btn = document.getElementById("fakturaBtn"+i);

        btn.addEventListener('click', function(){

            console.log(json[i].uuid)

            fetchFaktura = async() =>{
                const options = {
                    method: "POST",
                    body: JSON.stringify({uuid: json[i].uuid}),
                };

                let response = await fetch("/invoice", options)

                if (!response.ok){
                    console.log(response)
                    await getAllFn()
                    //return response.status

                }
                else{
                    console.log(response)
                    await getAllFn()
                    //return await response.json() // response.json

                }
            }

            fetchFaktura()
        })
    }
}

document.getElementById("generateBtn").addEventListener("click", function(){
    console.log("CLICK")

    getFn()
})

fetchPostAsync = async () => {

    const options = {
             method: "POST",
             body: {},
    };
 
    let response = await fetch("/generate", options)
 
    if (!response.ok){
       // console.log(response)
        return response.status

    }
    else{
       // console.log(response)
        return await response.json() // response.json

    }

 }

fetchPostAsyncAll = async () => {

    const options = {
        method: "POST",
        body: {},
    };

    let response = await fetch("/getAll", options)

    if (!response.ok){
        // console.log(response)
        return response.status

    }
    else{
        // console.log(response)
        return await response.json() // response.json

    }

}

