/**
 * Created by Administrator on 2017/12/25.
 */
function postToIframeMethed(methedName,data,backFun) {
    var win = document.getElementsByTagName('iframe')[0].contentWindow;
// 存入对象
    win.postMessage(JSON.stringify({method: methedName, data: data,backfun:backFun}), '*');
// 读取对象
}
window.onmessage = function(e) {
    var payload;
    try{
        payload= JSON.parse(e.data);
    }
    catch(error){
        payload=  e.data ;

    }
    switch (payload.method) {
        //2022-08-31
        case "queryJsonPointBySquareCallbackfun":{
            queryJsonPointBySquareCallbackfun(payload.data[0],payload.data[1],payload.data[2],payload.data[3]);
            break;
        }
        //2022-08-31
        case "moveInDrawLayerReturn":{
            moveInDrawLayerReturn(payload.data[0]);
            break;
        }
        //2022-08-31
        case "moveOutDrawLayerReturn":{
            moveOutDrawLayerReturn(payload.data[0]);
            break;
        }
        //2022-08-31
        case "pointClickReturn":{
            pointClickReturn(payload.data[0]);
            break;
        }
        //2022-09-07
        case "streetCenterPoint":{
            streetCenterClickReturn(payload.data[0],payload.data[1]);
            break;
        }
            //2022-10-09-cxz
        case "popupClickReturn":
        {
            doPopupClickReturn(payload.data[0])
            break
        }
          //  2022-10-09-cxz
    }
};
function ZoomIn(level) {
    postToIframeMethed("ZoomIn",level)
}

function ZoomOut(level) {
    postToIframeMethed("ZoomOut",level)
}
function Clear(type) {
    //var type = "drawLayer" // all  drawLayer   queryLayer
    postToIframeMethed("Clear",type)
}
function setCamera(isAnimation, pointX, pointY, pointZ, headingValue, tiltValue, scaleValue){
    postToIframeMethed("setCamera",[isAnimation, pointX, pointY, pointZ, headingValue, tiltValue, scaleValue]);
}
function ViewChange() {
    postToIframeMethed("ViewChange")
}
function fullExtent() {
    postToIframeMethed("fullExtent");
}
function doSetExtent(num) {
    postToIframeMethed("doSetExtent",num);
}
function measureSquare() {
    postToIframeMethed("measureSquare");
}
function measureLength() {
    postToIframeMethed("measureLength");
}
function downLoadPicture() {
    postToIframeMethed("downLoadPicture");
}
function doGetGraphicByJson(jsonStr,isGoTo,isPopup) {
    postToIframeMethed("doGetGraphicByJson",[jsonStr,isGoTo,isPopup]);
}
function drawSquare() {
    postToIframeMethed("drawSquare");
}
function query(Str,layerName) {
    postToIframeMethed("query",[Str,layerName]);
}

function queryByWhereStr(Str,layerName) {
    postToIframeMethed("queryByWhereStr",[Str,layerName]);
}

function doOpenFeatureLayer(layerId,layerVisible){
    postToIframeMethed("openFeatureLayer",[layerId,layerVisible])
}

function doOpenFeatureLayerByName(layerName,layerVisible){
    postToIframeMethed("openFeatureLayerByName",[layerName,layerVisible])
}
function doOpenFeatureLayer2ByName(layerName,layerVisible,renderer){
    postToIframeMethed("doOpenFeatureLayer2ByName",[layerName,layerVisible,renderer])
}

function doOpenFeatureLayer0(layerVisible){
    postToIframeMethed("openFeatureLayer0",[layerVisible])
}

function doOpenFeatureLayer1(layerVisible){
    postToIframeMethed("openFeatureLayer1",[layerVisible])
}
function doOpenFeatureLayer2(layerVisible){
    postToIframeMethed("openFeatureLayer2",[layerVisible])
}
function doOpenFeatureLayer3(layerVisible){
    postToIframeMethed("openFeatureLayer3",[layerVisible])
}

function doOpenFeatureLayer4(layerVisible){
    postToIframeMethed("openFeatureLayer4",[layerVisible])
}

function doOpenFeatureLayer5(layerVisible){
    postToIframeMethed("openFeatureLayer5",[layerVisible])
}
function doOpenFeatureLayer6(layerVisible){
    postToIframeMethed("openFeatureLayer6",[layerVisible])
}
function doOpenFeatureLayer7(layerVisible){
    postToIframeMethed("openFeatureLayer7",[layerVisible])
}
function doOpenFeatureLayer8(layerVisible){
    postToIframeMethed("openFeatureLayer8",[layerVisible])
}
function doOpenFeatureLayer9(layerVisible){
    postToIframeMethed("openFeatureLayer9",[layerVisible])
}

function doOpenFeatureLayer10(layerVisible){
    postToIframeMethed("openFeatureLayer10",[layerVisible])
}

function doFlashStatus(layerName)
{
    postToIframeMethed("doFlashStatus",[layerName])
}
function setCenterExtentByPointR(x,y,radius) {

    postToIframeMethed("setCenterExtent",[x,y,radius])
}

function doDrawCircle(color) {
    postToIframeMethed("drawCircle",[color]);
}

function doQueryByCircle(layerName,picUrl,width,height) {

    postToIframeMethed("queryByCircle",[layerName,picUrl,width,height])
}

//  2019 12 by hm
function doOnLocation(x,y,Attribute,ToolTip,ImgUrl,ImgWidth,ImgHeight){
    postToIframeMethed("onLocation",[x,y,Attribute,ToolTip,ImgUrl,ImgWidth,ImgHeight]);
}
function doMeasureLengthByPoint(x,y,x1,y1,backFun){
    postToIframeMethed("MeasureLengthByPoint",[x,y,x1,y1],backFun);
}
function doNewQuery(str,layerName,isgoto){
    postToIframeMethed("newQuery",[str,layerName,isgoto]);
}
function doGridQuery(str,isgoto){
    doNewQuery(str,"责任网格",isgoto);
}
function doOnLocationforGrid(x,y) {
    postToIframeMethed("onLocationforGrid",[x,y]);

}
function doOnLocationforAddress(x,y){
    postToIframeMethed("onLocationforAddress",[x,y]);
}
function doOnQueryByPoint(x,y,layername,radius,isshow,isGoTo){
    postToIframeMethed("onQueryByPoint",[x,y,layername,radius,isshow,isGoTo]);
}
function doOnQueryByGrid(grid,layername){
    postToIframeMethed("onQueryByGrid",[grid,layername]);
}
function doOnMapCenter(){
    postToIframeMethed("onMapCenter");
}
function doOnMapLevel(){
    postToIframeMethed("onMapLevel");
}
function doOnMapSetCenter(x,y){
    postToIframeMethed("onMapSetCenter",[x,y]);
}
function doOnGetXYbyAddress(str){
    postToIframeMethed("onGetXYbyAddress",[str]);
}
function doOnSetInitExtentByStr(layername,streetname){
    postToIframeMethed("onSetInitExtentByStr",[layername,streetname]);
}
function doOnQueryByCondition(str, layername, isShow, isGoTo){
    postToIframeMethed("onQueryByCondition",[str, layername, isShow, isGoTo]);
}
function doOpenFeatureLayerByNameandWhere(layername,type ,name,isGoTo,isOpen){
    postToIframeMethed("openFeatureLayerByNameandWhere",[layername,type ,name,isGoTo,isOpen]);
}
//2020 4 by hm
function doOnSetResizeType(type,radius,layername){
    postToIframeMethed("onSetResizeType",[type,radius,layername]);
}
function doOnSetLayerCluster(layername,iscluster){
    postToIframeMethed("onSetLayerCluster",[layername,iscluster]);
}
function doOnShowPolygonandText(jsonarr){
    postToIframeMethed("onShowPolygonandText",[jsonarr]);
}
////////////////////////////////////////////////////////////////////////
window.addEventListener('message',function(e){
    var data = e.data;
    switch(data.method){
        case "measureLengthCallback":{
            measureLengthCallback(data.data[0]);
            break;
        }
        case "identifyTaskcallbackfun":{
            identifyTaskcallbackfun(data.data[0]);
            break;
        }
        case "maploadCallback":{
            maploadCallback();
            break;
        }
        case "extentChangeCallback":{
            extentChangeCallback(data.data[0]);
            break;
        }
        case "addressdataCallback":{
            addressdataCallback(data.data[0]);
            break;
        }
        case "dragendCallback":{
            dragendCallback();
            break;
        }
        case "queryByGeometryAndLayer":{
            queryByGeometryAndLayer(data.data[0]);
            break;
        }
        case "mapCenterCallback":{
            mapCenterCallback(data.data[0]);
            break;
        }
        case "mapOnclickCallback":{
            mapOnclickCallback(data.data[0], data.data[1]);
            break;
        }
        case "mapOnclickCallbackOfPoint":{
            mapOnclickCallbackOfPoint(data.data[0], data.data[1]);
            break;
        }
        case "mapOnclickCallbackOfRoadName":{
            mapOnclickCallbackOfRoadName(data.data[0], data.data[1]);
            break;
        }
        case "mapOnclickCallbackOfPointDraw":{
            mapOnclickCallbackOfPointDraw(data.data[0], data.data[1]);
            break;
        }
        case "mapOnBuildClickCallback":{
            mapOnBuildClickCallback(data.data[0],data.data[1]);
            break;
        }
        case "mapLevelCallback":{
            mapLevelCallback(data.data[0]);
            break;
        }
        case "resizeCallback":{
            resizeCallback();
            break;
        }
        case "XYbyAddressCallback":{
            XYbyAddressCallback(data.data);
            break;
        }
        case "XYbyAddressCallback2":{
            XYbyAddressCallback2(data.data);
            break;
        }
        case "mapAnimationInProgressCallback":{
            mapAnimationInProgressCallback();
            break;
        }
        case "mapDragingCallback":{
            mapDragingCallback();
            break;
        }
        case "onDrawPolygoncallbackfun":{
            onDrawPolygoncallbackfun(data.data[0]);
            break;
        }
        case "PageloadedCallback":{
	    PageloadedCallbackfun(data.data[0]);
            break;
        }
        case "setLayerRandererCallback":{
	        setLayerRandererCallbackfun(data.data[0]);
            break;
        }
    }
},false);

function measureLengthCallback(len){
    console.log(len);
}
function identifyTaskcallbackfun(results){
    console.log("网格编码="+results);
}
function maploadCallback(){
	doOnHiddenWidgetAll();
    console.log("maploaded");
    setTimeout(function() {
    	 window.initMapInfo();
    }, 1500);
}
function addressdataCallback(address){
    console.log(address);
}
function dragendCallback(){
    console.log("dragend");
}
function queryByGeometryAndLayer(data){
     // alert(data);
    console.log(data.length)
}
function mapCenterCallback(data){
    console.log(data);
}
function mapOnclickCallback(data, gridid){
    console.log("触发点击事件======="+gridid);
	window.ejectViewialog(data);
}
//2022-09-29
function mapOnclickCallbackOfPoint(x,y) {
    console.log("point点击事件")
    console.log(x,y)
}
function mapOnclickCallbackOfRoadName(x,y) {
    console.log("路名",x,y)
}
//2022-09-29
function mapOnclickCallbackOfPointDraw(x,y) {
    console.log("pointDraw点击事件")
    console.log(x,y)
}
function mapOnBuildClickCallback(data,positionPoint) {
    console.log(data)
    console.log(positionPoint)
}
function mapLevelCallback(data){
   console.log(data);
}
function resizeCallback(){
    console.log("mapresize");
}
function XYbyAddressCallback(data){
    console.log(data)
    // alert(data);
}
function XYbyAddressCallback2(data){
    console.log(data)
    // alert(data);
}
function mapAnimationInProgressCallback(){
    console.log("mapAnimationInProgressCallback");
}
function mapDragingCallback(){
    console.log("mapDragingCallback");
}
function onDrawPolygoncallbackfun(data){
    console.log(data);
}
//回调
function extentChangeCallback(extent){
    console.log(extent);
}
function queryJsonPointBySquareCallbackfun(id1,where,id2,dataList) {
    console.log(id1,where,id2,dataList);
}

function doMakeCircleByData(lng,lat,radius,fillColor,fillTransparency,borderColor,borderTransparency,outlineWidth,ifmany){
    postToIframeMethed("makeCircleByJson", [lng,lat,radius,fillColor,fillTransparency,borderColor,borderTransparency,outlineWidth,ifmany])
}

function doPopupIn(popupInfoArray,ifneedX,ifneedarrow){
    postToIframeMethed("onPopupIn",[popupInfoArray,ifneedX,ifneedarrow]);
}

function doClosePopupIn(PopupIdArray){
    postToIframeMethed("onPopupClose",[PopupIdArray]);
}

function doMakeHeatmap(data,colorStops,blurRadius,maxPixelIntensity,minPixelIntensity,field,layerid) {
    postToIframeMethed("makeHeatmap",[data,colorStops,blurRadius,maxPixelIntensity,minPixelIntensity,field,layerid]);
}


function doRemoveHeatmap() {
    postToIframeMethed("removeHeatmap");
}

function doAddDustbin(point) {
    postToIframeMethed("addDustbin",[point]);
}
//2022-09-06更换
function doPositionToStreet(type,where) {
    postToIframeMethed("PositionToStreet",[type,where]);
}
//2022-09-06更换
function doGotoPositionByPoint(x,y,zoom,layerid) {
    postToIframeMethed("GotoPositionByPoint",[x,y,zoom,layerid]);
}
//2022-09-07
function doShowAreaName(type,fieldName,bool,size,color) {
    postToIframeMethed("ShowAreaName",[type,fieldName,bool,size,color]);
}
//2022-09-07
function doQueryCenterPointByStreetName(streetName) {
    postToIframeMethed("QueryCenterPointByStreetName",[streetName]);
}
function doQuery3DBuilding(code) {
    postToIframeMethed("query3DBuilding",[code]);
}
function doColor3DBuilding(code,symbol) {
    postToIframeMethed("color3DBuilding",[code,symbol]);
}
function doGotoPositionByObjectID(code) {
    postToIframeMethed("gotoPositionByObjectID",[code]);
}
function doInitBuild() {
    postToIframeMethed("doInitBuild");
}
function doGetCamera() {
    postToIframeMethed("getCamera");
}
//2022-10-02-cxz-start
function doOnDrawPolygonCircle(color,outline){
    postToIframeMethed("onDrawPolygonCircle",[color,outline]);
}
function doOnLocationGetLatLon(color){
    postToIframeMethed("onLocationGetLatLon",[color]);
}
function doOnDrawPolygonSquare(color,outline){
    postToIframeMethed("onDrawPolygonSquare",[color,outline]);
}function doOnDrawPolygon(color,outline){
    postToIframeMethed("onDrawPolygon",[color,outline]);
}
//2022-10-02-cxz-end
//2022-08-31
function doOnQueryJsonPointBySquare(layerid) {
    postToIframeMethed("onQueryJsonPointBySquare",[layerid]);
}
//2022-08-31
function doPersonTrack(trackJson){
    //轨迹
    postToIframeMethed("onPersonTrack",[trackJson]);
}
//2022-08-31
function doCreateAggregationLayer(json,wordColor,pointColor) {
    postToIframeMethed("onCreateAggregationLayer",[json,wordColor,pointColor]);
}
//2022-08-31
function doCloseAggregationLayer() {
    postToIframeMethed("onCloseAggregationLayer",[ ]);
}
//2022-08-31
function doOnLightArea(type, where, color, orderField) {
    postToIframeMethed("onLightArea", [type, where, color, orderField]);
}
// function doOnLightArea(layerName, where, colorList, orderField){
//     postToIframeMethed("highLightArea", [layerName, where, colorList, orderField])
// }
function doEchartsRoute(dataArray, color, imgSrc, imgsize) {
    postToIframeMethed("onEchartsRoute", [dataArray, color, imgSrc, imgsize]);
}function closeEchartsRoute() {
    postToIframeMethed("onCloseEchartsLayer",[]);
}
//2022-08-31
function doStatisticalClick(x,y,xAxis,data) {
    postToIframeMethed("onStatisticalClick", [x,y,xAxis,data]);
}
//2022-08-31
function doCloseStatisticalClick( ) {
    postToIframeMethed("onCloseStatisticalClick", []);
}
function doOnHiddenWidgetAll( ) {
    postToIframeMethed("onHiddenWidgetAll");
}
function OnAddScaleBar(style,unit,position) {
    postToIframeMethed("AddScaleBar",[style,unit,position]);
}
//2022-08-31
function doOnPoiQuery(where,isGoTo) {
    postToIframeMethed("doOnPoiQuery", [where,isGoTo]);
}
//2022-08-31
function doOnExtentChange( ) {
    postToIframeMethed("onExtentChange");
}
//2022-08-31
function doOnMouseMove( ) {
    postToIframeMethed("onMouseMove");
}
//2022-08-31
function doOnPointClick( ) {
    postToIframeMethed("onPointClick");
}
function onStartDrawPoint() {
    postToIframeMethed("onStartDrawPoint");
}
function onEndDrawPoint() {
    postToIframeMethed("onEndDrawPoint");
}
//2022-09-29
function onGoToYangPu() {
    postToIframeMethed("onGoToYangPu");
}
//2022-09-29
function onGoToPoint(x,y) {
    postToIframeMethed("onGoToPoint",[x,y]);
}
function onGoToRoad(roadName) {
    postToIframeMethed("onGoToRoad",[roadName]);
}
function onSet3DLayerVisible(Visible,id,url) {
    postToIframeMethed("et3DLayerVisible",[Visible,id,url]);
}
function OnAddFeatureLayerByData(jsonArray, renderer, labelClass, id, fields,definitionExpression,ifshowout) {
    postToIframeMethed("AddFeatureLayerByData",[jsonArray, renderer, labelClass, id, fields,definitionExpression,ifshowout]);
}
function OnAddFeatureLayerByUrl(jsonArray, renderer, labelClass, id, fields,definitionExpression,title) {
    postToIframeMethed("AddFeatureLayerByUrl",[jsonArray, renderer, labelClass, id, fields,definitionExpression,title]);
}
function OnsetLayerRanderer(id,renderer,definitionExpression) {
    postToIframeMethed("setLayerRanderer",[id,renderer,definitionExpression]);
}function OncleanFeatureLayerbyName(layerArray) {
    postToIframeMethed("cleanFeatureLayerbyName",[layerArray]);
}
function doOngetLayerByLayerIdNew(layerName){
    postToIframeMethed("getLayerByLayerIdNew", [layerName])
}
function MethodOfgetMapUrl(layerName1,layerName2){
    postToIframeMethed("TheMapUrl", [layerName1,layerName2])
}
function MethodOfTheBuildThreeWall(data){
    postToIframeMethed("BuildThreeWall", [data])
}
function MethodOfEchartsLine(dataArray, color, imgSrc, imgsize){
    postToIframeMethed("onEchartsLine", [dataArray, color, imgSrc, imgsize])
}
function FunqueryForMapsStr(id1, where, id2){
    postToIframeMethed("queryForMapsStr", [id1, where, id2])
}
function MethodOfClearHighLight(){
    postToIframeMethed("ClearHighLight")
}
function PageloadedCallbackfun(data){
	console.log(data);
}
function setLayerRandererCallbackfun(data){
	console.log(data);
}
function TheFunGetTheExtent(id1, where, id2){
	postToIframeMethed("GetTheExtent")
}






function moveInDrawLayerReturn(data){
	console.log("moveInDrawLayerReturn输出===",data);
}


function moveOutDrawLayerReturn(data){
	console.log("moveOutDrawLayerReturn输出===",data);
}

