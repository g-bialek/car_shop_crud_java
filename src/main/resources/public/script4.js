window.onload = () =>{
    getAllFn()
    getAllInv()
    getYearInv()
    getPriceInv()
}

var invDates = []
var invPricesMin = []
var invPricesMax = []

getFn = async() =>{
    console.log("TEST")
    let json = await fetchPostAsync()
    console.log(json)
    document.getElementById("mainTable").innerHTML = ""
    for(let i=0;i<json.length;i++){
        var newCell = `<div class="tableCell">`
        newCell += `<div>${json[i].id}</div>`
        newCell += `<div>${json[i].model}</div>`
        newCell += `<div>${json[i].rok}</div>`
        newCell += `<div class="airbagsCell">`
        for(let x=0;x<json[i].airbags.length;x++){
            newCell +=  `<label>${JSON.stringify(json[i].airbags[x].discription)}:${JSON.stringify(json[i].airbags[x].value)}</label>`
        }
        newCell += `</div>`
        newCell += `<div style="background-color:${json[i].kolor}; width:50px; height:50px; border-radius: 10px "></div>`
        newCell += `<img src="/thumbSmall?path=${json[i].model}.jpeg" style=" width:50px; height:50px; border-radius: 10px "></img>`
        newCell += `<div>${json[i].data.year}/${json[i].data.month}/${json[i].data.day}</div>`
        newCell += `<div>${json[i].cena}</div>`
        newCell += `<div>${Math.floor(json[i].vat * 100)}</div>`
        document.getElementById("mainTable").innerHTML += newCell
    }

    // for(let i=0;i<json.length;i++){
    //     const btn = document.getElementById("fakturaBtn"+i);

    //     btn.addEventListener('click', function(){

    //         console.log(json[i].uuid)

    //         fetchFaktura = async() =>{
    //             const options = {
    //                 method: "POST",
    //                 body: JSON.stringify({uuid: json[i].uuid}),
    //             };

    //             let response = await fetch("/invoice", options)

    //             if (!response.ok){
    //                 console.log(response)
    //                 await getAllFn()
    //                 //return response.status

    //             }
    //             else{
    //                 console.log(response)
    //                 await getAllFn()
    //                 //return await response.json() // response.json

    //             }
    //         }

    //         fetchFaktura()
    //     })
    // }
}

getAllFn = async() =>{
    console.log("TEST")
    let json = await fetchPostAsyncAll()
    console.log(json)
    document.getElementById("mainTable").innerHTML = ""
    for(let i=0;i<json.length;i++){
        var newCell = `<div class="tableCell">`
        newCell += `<div>${json[i].id}</div>`
        newCell += `<div>${json[i].model}</div>`
        newCell += `<div>${json[i].rok}</div>`
        newCell += `<div class="airbagsCell">`
        for(let x=0;x<json[i].airbags.length;x++){
            newCell +=  `<label>${JSON.stringify(json[i].airbags[x].discription)}:${JSON.stringify(json[i].airbags[x].value)}</label>`
        }
        newCell += `</div>`
        newCell += `<div style="background-color:${json[i].kolor}; width:50px; height:50px; border-radius: 10px "></div>`
        newCell += `<img src="/thumbSmall?path=${json[i].model}.jpeg" style=" width:50px; height:50px; border-radius: 10px "></img>`
        newCell += `<div>${json[i].data.year}/${json[i].data.month}/${json[i].data.day}</div>`
        newCell += `<div>${json[i].cena}</div>`
        newCell += `<div>${Math.floor(json[i].vat * 100)}</div>`
        document.getElementById("mainTable").innerHTML += newCell
    }

    // for(let i=0;i<json.length;i++){
    //     const btn = document.getElementById("fakturaBtn"+i);

    //     btn.addEventListener('click', function(){

    //         console.log(json[i].uuid)

    //         fetchFaktura = async() =>{
    //             const options = {
    //                 method: "POST",
    //                 body: JSON.stringify({uuid: json[i].uuid}),
    //             };

    //             let response = await fetch("/invoice", options)

    //             if (!response.ok){
    //                 console.log(response)
    //                 await getAllFn()
    //                 //return response.status

    //             }
    //             else{
    //                 console.log(response)
    //                 await getAllFn()
    //                 //return await response.json() // response.json

    //             }
    //         }

    //         fetchFaktura()
    //     })
    // }
}

getAllInv = async() =>{
    let json = await fetchAllInv()
    document.getElementById("invAllCarsLinks").innerHTML = ""
    for(let i=0;i<json.length;i++){
        timestamp = parseInt(json[i])
        date = new Date(timestamp)
        console.log(date)
        printout = date.getDate() + "/" + (date.getMonth()+1) + "/" + date.getFullYear() + " " + date.getHours() + ":" + date.getMinutes() + ":" + date.getSeconds() 
        document.getElementById("invAllCarsLinks").innerHTML += ` <a href="/getAllCarsInv?name=${json[i]}" title="faktura za wszystkie auta z ->${printout}">pobierz</a>`
    }
}

getYearInv = async() =>{
    let json = await fetchYearInv()
    console.log(json)

    document.getElementById("invByDateLinks").innerHTML = ""
    for(let i=0;i<json.length;i++){
        timestamp = parseInt(json[i])
        date = new Date(timestamp)
        console.log(date)
        printout = date.getDate() + "/" + (date.getMonth()+1) + "/" + date.getFullYear() + " " + date.getHours() + ":" + date.getMinutes() + ":" + date.getSeconds() 
        document.getElementById("invByDateLinks").innerHTML += ` <a href="/getByYearInv?name=${json[i]}" title="faktura za auta z ${invDates[i]} z ->${printout}"">pobierz</a>`
    }
}

getPriceInv = async() =>{
    let json = await fetchPriceInv()
    console.log(json)

    document.getElementById("invByPriceLinks").innerHTML = ""
    for(let i=0;i<json.length;i++){
        timestamp = parseInt(json[i])
        date = new Date(timestamp)
        console.log(date)
        printout = date.getDate() + "/" + (date.getMonth()+1) + "/" + date.getFullYear() + " " + date.getHours() + ":" + date.getMinutes() + ":" + date.getSeconds() 
        document.getElementById("invByPriceLinks").innerHTML += ` <a href="/getByPriceInv?name=${json[i]}" title="faktura za auta od ${invPricesMin[i]} do ${invPricesMax[i]} z ->${printout}">pobierz</a>`
    }
}

getInvAllCars = async() =>{
    let json = await sendInvAllCars()
    console.log(json)

    document.getElementById("invAllCarsLinks").innerHTML = ""
    for(let i=0;i<json.length;i++){
        timestamp = parseInt(json[i])
        date = new Date(timestamp)
        console.log(date)
        printout = date.getDate() + "/" + (date.getMonth()+1) + "/" + date.getFullYear() + " " + date.getHours() + ":" + date.getMinutes() + ":" + date.getSeconds() 
        document.getElementById("invAllCarsLinks").innerHTML += ` <a href="/getAllCarsInv?name=${json[i]}" title="faktura za wszystkie auta z ->${printout}"">pobierz</a>`
    }

}

getInvByYear = async() =>{
    let json = await sendInvByYear()
    console.log(json)

    document.getElementById("invByDateLinks").innerHTML = ""
    for(let i=0;i<json.length;i++){
        timestamp = parseInt(json[i])
        date = new Date(timestamp)
        console.log(date)
        printout = date.getDate() + "/" + (date.getMonth()+1) + "/" + date.getFullYear() + " " + date.getHours() + ":" + date.getMinutes() + ":" + date.getSeconds() 
        document.getElementById("invByDateLinks").innerHTML += ` <a href="/getByYearInv?name=${json[i]}" title="faktura za auta z ${invDates[i]} z ->${printout}">pobierz</a>`
    }

}

getInvByPrice = async() =>{
    let json = await sendInvByPrice()
    console.log(json)

    document.getElementById("invByPriceLinks").innerHTML = ""
    for(let i=0;i<json.length;i++){
        timestamp = parseInt(json[i])
        date = new Date(timestamp)
        console.log(date)
        printout = date.getDate() + "/" + (date.getMonth()+1) + "/" + date.getFullYear() + " " + date.getHours() + ":" + date.getMinutes() + ":" + date.getSeconds() 
        document.getElementById("invByPriceLinks").innerHTML += ` <a href="/getByPriceInv?name=${json[i]}" title="faktura za auta od ${invPricesMin[i]} do ${invPricesMax[i]} z ->${printout}">pobierz</a>`
    }

}



document.getElementById("generateBtn").addEventListener("click", function(){
    console.log("CLICK")

    getFn()
})

document.getElementById("genInvAllCars").addEventListener("click", function(){
    getInvAllCars()
})

document.getElementById("genInvByDate").addEventListener("click", function(){
    getInvByYear()
})

document.getElementById("genInvByPrice").addEventListener("click", function(){
    getInvByPrice()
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

sendInvAllCars = async() =>{

    const options = {
        method: "POST",
        body: {},
    };

    let response = await fetch("/invAllCars", options)

    if (!response.ok){
        //console.log(response.json())
        return response.status

    }
    else{
        alert("faktura za wszystkie auta wygenerowana")
        //console.log(response.json())
        return await response.json() // response.json

    }
}

sendInvByYear = async() =>{

    year = document.getElementById("chooseYear").value



    const options = {
        method: "POST",
        body: JSON.stringify({year: year}),
    };

    let response = await fetch("/invByYear", options)

    if (!response.ok){
        //console.log(response.json())
        return response.status

    }
    else{
        //console.log(response.json())
        alert(`faktura za auta z roku: ${year} wygenerowana`)
        invDates.push(year)
        return await response.json() // response.json

    }
}

sendInvByPrice = async() =>{

    min = document.getElementById("startPrice").value
    max = document.getElementById("endPrice").value

    const options = {
        method: "POST",
        body: JSON.stringify({min: min, max:max}),
    };

    let response = await fetch("/invByPrice", options)

    if (!response.ok){
        //console.log(response.json())
        return response.status

    }
    else{
        //console.log(response.json())
        alert(`faktura za auta z przedziału cenowego ${min} - ${max} wygenerowana`)
        invPricesMin.push(min)
        invPricesMax.push(max)
        return await response.json() // response.json

    }
}

fetchAllInv = async() =>{
    const options = {
        method: "POST",
        body: {},
    };

    let response = await fetch("/allCarsInv", options)

    if (!response.ok){
        //console.log(response.json())
        return response.status

    }
    else{
        //console.log(response.json())
        return await response.json() // response.json

    }
}

fetchYearInv = async() =>{
    const options = {
        method: "POST",
        body: {},
    };

    let response = await fetch("/yearCarsInv", options)

    if (!response.ok){
        //console.log(response.json())
        return response.status

    }
    else{
        //console.log(response.json())
        return await response.json() // response.json

    }
}

fetchPriceInv = async() =>{
    const options = {
        method: "POST",
        body: {},
    };

    let response = await fetch("/priceCarsInv", options)

    if (!response.ok){
        //console.log(response.json())
        return response.status

    }
    else{
        //console.log(response.json())
        return await response.json() // response.json

    }
}


