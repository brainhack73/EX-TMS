Date.prototype.format = function (f) {
  if (!this.valueOf()) return ' '

  var weekName = [
    '일요일',
    '월요일',
    '화요일',
    '수요일',
    '목요일',
    '금요일',
    '토요일',
  ]
  var d = this

  return f.replace(/(yyyy|yy|MM|dd|E|hh|mm|ss|a\/p)/gi, function ($1) {
    switch ($1) {
      case 'yyyy':
        return d.getFullYear()
      case 'yy':
        return (d.getFullYear() % 1000).zf(2)
      case 'MM':
        return (d.getMonth() + 1).zf(2)
      case 'dd':
        return d.getDate().zf(2)
      case 'E':
        return weekName[d.getDay()]
      case 'HH':
        return d.getHours().zf(2)
      case 'hh':
        var h = d.getHours() % 12
        return (h ? h : 12).zf(2)
      case 'mm':
        return d.getMinutes().zf(2)
      case 'ss':
        return d.getSeconds().zf(2)
      case 'a/p':
        return d.getHours() < 12 ? '오전' : '오후'
      default:
        return $1
    }
  })
}

String.prototype.comma = function () {
  if (this) {
    var temp = this // (this == "") ? "" :
    // (isNaN(parseInt(this.uncomma()) == true ?
    // "":parseInt(this.uncomma()) ) + "");
    if (isNaN(parseInt(this.uncomma()))) {
      temp = ''
    } else {
      temp = this.uncomma()
    }
    var zeroDel = temp.replace(/\B(?=(\d{3})+(?!\d))/g, ',')
    return zeroDel
  } else {
    return 0
  }
}
Number.prototype.comma = function () {
  if (this) {
    var temp = this == '' ? '0' : this + ''
    var zeroDel = temp.replace(/\B(?=(\d{3})+(?!\d))/g, ',')
    return zeroDel
  } else {
    return 0
  }
}
String.prototype.uncomma = function () {
  var temp = this.replace(/\,/g, '')
  return temp
}
Number.prototype.uncomma = function () {
  return this
}

String.prototype.string = function (len) {
  var s = '',
    i = 0
  while (i++ < len) {
    s += this
  }
  return s
}
String.prototype.zf = function (len) {
  return '0'.string(len - this.length) + this
}
Number.prototype.zf = function (len) {
  return this.toString().zf(len)
}

function addClientCdChangeEvent(id, secondInputArr, callbackFunc) {
  var inputClientCd = $('#' + id + 'Cd')
  var inputClientNm = $('#' + id + 'Nm')
  var tempInputCd
  var tempInputNm
  inputClientCd.on('change', function (e) {
    var jsonObject = {
      searchClientCd: inputClientCd.val(),
    }
    var jsonStr = JSON.stringify(jsonObject)

    if (inputClientCd.val().trim().length != 0) {
      App.prcsStart()
      $.ajax({
        url: '/ctrl/common/clientDirectSearch',
        type: 'POST',
        datatype: 'JSON',
        contentType: 'application/json;  charset=utf-8',
        data: jsonStr,
        success: function (data) {
          App.prcsEnd()
          var dataCheck = data.dt_grid
          //검색결과 하나
          if (dataCheck.length == 1) {
            inputClientCd.val(dataCheck[0].CLIENT_CD)
            inputClientNm.val(dataCheck[0].CLIENT_NM)
            //검색결과 하나가 아닐때, 팝업이 떠있지 않은 상태
          } else if (
            dataCheck.length != 1 &&
            $('modalClientPopup').length == 0
          ) {
            PopApp.paragonOpenPopup({
              ajaxUrl: '/ctrl/common/clientPopup',
              data: { clientCd: inputClientCd.val() },
              id: 'modalClientPopup',
              width: '550',
              btnName: '수정',
              domainId: 'PWMCM105Q_P1',
              onload: function (modal) {
                // 팝업화면 클릭 시 code, name.
                var callBack = {
                  CLIENT_CD: id + 'Cd', // "", "text box id"
                  CLIENT_NM: id + 'Nm',
                }
                App.setElIds(callBack)
                modal.show()
              },
            })
          }
        },
      })
    } else {
      inputClientNm.val('')
    }
    for (var index in secondInputArr) {
      tempInputCd = $('#' + secondInputArr[index] + 'Cd')
      tempInputNm = $('#' + secondInputArr[index] + 'Nm')
      tempInputCd.val('')
      tempInputNm.val('')
    }

    if (callbackFunc != undefined) callbackFunc()
  })
}

function addDistributionCenterCdChangeEvent(id, callbackFunc) {
  var inputDcCd = $('#' + id + 'Cd')
  var inputDcNm = $('#' + id + 'Nm')
  var tempInputCd
  var tempInputNm
  inputDcCd.on('change', function (e) {
    var jsonObject = {
      dcCd: inputDcCd.val(),
    }
    var jsonStr = JSON.stringify(jsonObject)

    if (inputDcCd.val().trim().length != 0) {
      App.prcsStart()
      $.ajax({
        url: '/ctrl/common/listDcPop',
        type: 'POST',
        datatype: 'JSON',
        contentType: 'application/json;  charset=utf-8',
        data: jsonStr,
        success: function (data) {
          App.prcsEnd()
          var dataCheck = data.dt_grid
          //검색결과 하나
          if (dataCheck.length == 1) {
            inputDcCd.val(dataCheck[0].DC_CD)
            inputDcNm.val(dataCheck[0].DC_NM)
            //검색결과 하나가 아닐때, 팝업이 떠있지 않은 상태
          } else if (dataCheck.length != 1 && $('modalDcPopup').length == 0) {
            PopApp.paragonOpenPopup({
              ajaxUrl: '/ctrl/common/dcPopup',
              data: { dcCd: inputDcCd.val() },
              id: 'modalDcPopup',
              width: '550',
              btnName: '수정',
              domainId: 'PWMCM101Q_P1',
              onload: function (modal) {
                modal.show()
              },
              callback: function (rowData) {
                $('#' + id + 'Cd').val(rowData.DC_CD)
                $('#' + id + 'Nm').val(rowData.DC_NM)
              },
            })
          }
        },
      })
    } else {
      inputDcNm.val('')
    }
    if (callbackFunc != undefined) callbackFunc()
  })
}
// 구역코드
function addAreaCdChangeEvent(id) {
  var inputAreaCd = $('#' + id + 'Cd')
  var inputAreaNm = $('#' + id + 'Nm')
  var tempInputCd
  var tempInputNm

  var inputDcCd = $('#' + id + 'DcCd')
  console.log(inputDcCd.val())
  inputAreaCd.on('change', function (e) {
    var jsonObject = {
      dcCd: inputDcCd.val(),
      areaCd: inputAreaCd.val(),
    }
    var jsonStr = JSON.stringify(jsonObject)

    if (inputAreaCd.val().trim().length != 0) {
      App.prcsStart()
      $.ajax({
        url: '/ctrl/common/listAreaPop',
        type: 'POST',
        datatype: 'JSON',
        contentType: 'application/json;  charset=utf-8',
        data: jsonStr,
        domainId: 'PWMCM102Q_P1',
        success: function (data) {
          App.prcsEnd()
          var dataCheck = data.dt_grid
          //검색결과 하나
          if (dataCheck.length == 1) {
            inputAreaCd.val(dataCheck[0].AREA_CD)
            inputAreaNm.val(dataCheck[0].AREA_NM)
            //검색결과 하나가 아닐때, 팝업이 떠있지 않은 상태
          } else if (dataCheck.length != 1 && $('modalAreaPopup').length == 0) {
            PopApp.paragonOpenPopup({
              ajaxUrl: '/ctrl/common/areaPopup',
              data: {
                dcCd: inputDcCd.val(),
                areaCd: inputAreaCd.val(),
              },
              id: 'modalAreaPopup',
              width: '550',
              btnName: '수정',
              domainId: 'PWMCM102Q_P1',
              onload: function (modal) {
                modal.show()
              },
              callback: function (rowData) {
                $('#' + id + 'Cd').val(rowData.AREA_CD)
                $('#' + id + 'Nm').val(rowData.AREA_NM)
              },
            })
          }
        },
      })
    } else {
      inputAreaNm.val('')
    }
  })
}

function addZoneCdChangeEvent(id) {
  var inputZoneCd = $('#' + id + 'Cd')
  var inputZoneNm = $('#' + id + 'Nm')
  var tempInputCd
  var tempInputNm

  inputZoneCd.on('change', function (e) {
    var jsonObject = {
      zoneCd: $('#' + id + 'Cd').val(),
    }
    var jsonStr = JSON.stringify(jsonObject)

    if (inputZoneCd.val().trim().length != 0) {
      App.prcsStart()
      $.ajax({
        url: '/ctrl/common/listZonePop',
        type: 'POST',
        datatype: 'JSON',
        contentType: 'application/json;  charset=utf-8',
        domainId: 'PWMCM103Q_P1',
        data: jsonStr,
        success: function (data) {
          App.prcsEnd()
          var dataCheck = data.dt_grid
          //검색결과 하나
          if (dataCheck.length == 1) {
            inputZoneCd.val(dataCheck[0].ZONE_CD)
            inputZoneNm.val(dataCheck[0].ZONE_NM)
            //검색결과 하나가 아닐때, 팝업이 떠있지 않은 상태
          } else if (dataCheck.length != 1 && $('modalZonePopup').length == 0) {
            PopApp.paragonOpenPopup({
              ajaxUrl: '/ctrl/common/zonePopup',
              data: { zoneCd: inputZoneCd.val() },
              id: 'modalZonePopup',
              width: '550',
              btnName: '수정',
              domainId: 'PWMCM103Q_P1',
              onload: function (modal) {
                modal.show()
              },
              callback: function (rowData) {
                $('#' + id + 'Cd').val(rowData.ZONE_CD)
                $('#' + id + 'Nm').val(rowData.ZONE_NM)
              },
            })
          }
        },
      })
    } else {
      inputZoneNm.val('')
    }
  })
}

//규격
function addSpecCdChangeEvent(id) {
  var inputSpecCd = $('#' + id + 'Cd')
  var inputSpecNm = $('#' + id + 'Nm')
  var tempInputCd
  var tempInputNm
  inputSpecCd.on('change', function (e) {
    var jsonObject = {
      specCd: $('#' + id + 'Cd').val(),
    }
    var jsonStr = JSON.stringify(jsonObject)

    if (inputSpecCd.val().trim().length != 0) {
      App.prcsStart()
      $.ajax({
        url: '/ctrl/common/listSpecPop',
        type: 'POST',
        datatype: 'JSON',
        contentType: 'application/json;  charset=utf-8',
        data: jsonStr,
        success: function (data) {
          App.prcsEnd()
          var dataCheck = data.dt_grid
          //검색결과 하나
          if (dataCheck.length == 1) {
            inputSpecCd.val(dataCheck[0].SPEC_CD)
            inputSpecNm.val(dataCheck[0].SPEC_NM)
            //검색결과 하나가 아닐때, 팝업이 떠있지 않은 상태
          } else if (dataCheck.length != 1 && $('modalSpecPopup').length == 0) {
            PopApp.paragonOpenPopup({
              ajaxUrl: '/ctrl/common/specPop',
              data: { specCd: inputSpecCd.val() },
              id: 'modalSpecPopup',
              width: '550',
              btnName: '수정',
              domainId: 'PWMMS109E_P1',
              onload: function (modal) {
                modal.show()
              },
              callback: function (rowData) {
                $('#' + id + 'Cd').val(rowData.SPEC_CD)
                $('#' + id + 'Nm').val(rowData.SPEC_NM)
              },
            })
          }
        },
      })
    } else {
      inputSpecNm.val('')
    }
  })
}
function addItemCdChangeEvent(id, client, callbackFunc) {
  var inputItemCd = $('#' + id + 'Cd')
  var inputItemNm = $('#' + id + 'Nm')
  var tempInputCd
  var tempInputNm
  inputItemCd.on('change', function (e) {
    var jsonObject = {
      itemCd: inputItemCd.val(),
      paramCd: inputItemCd.val(),
      clientCd: $('#' + client + 'Cd').val(),
    }
    var jsonStr = JSON.stringify(jsonObject)
    if (inputItemCd.val().trim().length != 0) {
      App.prcsStart()
      $.ajax({
        url: '/ctrl/common/listItemPop',
        type: 'POST',
        datatype: 'JSON',
        contentType: 'application/json;  charset=utf-8',
        data: jsonStr,
        success: function (data) {
          App.prcsEnd()
          var dataCheck = data.dt_grid
          //검색결과 하나
          if (dataCheck.length == 1) {
            inputItemCd.val(dataCheck[0].ITEM_CD)
            inputItemNm.val(dataCheck[0].ITEM_DETAIL_NM)
            //검색결과 하나가 아닐때, 팝업이 떠있지 않은 상태
          } else if (dataCheck.length != 1 && $('modalItemPopup').length == 0) {
            PopApp.paragonOpenPopup({
              ajaxUrl: '/ctrl/common/itemPop',
              data: jsonObject,
              id: 'modalItemPopup',
              width: '550',
              btnName: '수정',
              domainId: 'PWMMS109E_P1',
              onload: function (modal) {
                // 팝업화면 클릭 시 code, name.
                var callBack = {
                  ITEM_CD: id + 'Cd', // "", "text box id"
                  ITEM_NM: id + 'Nm',
                }
                App.setElIds(callBack)
                modal.show()
              },
              callback: function (rowData) {
                $('#' + id + 'Cd').val(rowData.ITEM_CD)
                $('#' + id + 'Nm').val(rowData.ITEM_DETAIL_NM)
              },
            })
          }
        },
      })
    } else {
      inputItemNm.val('')
    }

    if (callbackFunc != undefined) callbackFunc()
  })
}

function addLocCdChangeEvent(id) {
  var inputLocCd = $('#' + id + 'Cd')
  var inputLocNm = $('#' + id + 'Nm')
  var tempInputCd
  var tempInputNm
  inputLocCd.on('change', function (e) {
    var jsonObject = {
      paramCd: inputLocCd.val(),
    }
    var jsonStr = JSON.stringify(jsonObject)
    if (inputLocCd.val().trim().length != 0) {
      App.prcsStart()
      $.ajax({
        url: '/ctrl/common/listLocPop',
        type: 'POST',
        datatype: 'JSON',
        contentType: 'application/json;  charset=utf-8',
        data: jsonStr,
        success: function (data) {
          App.prcsEnd()
          var dataCheck = data.dt_grid
          //검색결과 하나
          if (dataCheck.length == 1) {
            inputLocCd.val(dataCheck[0].LOC_CD)
            inputLocNm.val(dataCheck[0].LOC_NM)
            //검색결과 하나가 아닐때, 팝업이 떠있지 않은 상태
          } else if (dataCheck.length != 1 && $('modalLocPopup').length == 0) {
            PopApp.paragonOpenPopup({
              ajaxUrl: '/ctrl/common/locPopup',
              data: jsonObject,
              id: 'modalLocPopup',
              width: '550',
              btnName: '수정',
              domainId: 'PWMCM104Q_P1',

              onload: function (modal) {
                // 팝업화면 클릭 시 code, name.
                var callBack = {
                  LOC_CD: id + 'Cd', // "", "text box id"
                  LOC_NM: id + 'Nm',
                }
                App.setElIds(callBack)
                modal.show()
              },
              callback: function (rowData) {
                $('#' + id + 'Cd').val(rowData.LOC_CD)
                $('#' + id + 'Nm').val(rowData.LOC_NM)
              },
            })
          }
        },
      })
    } else {
      inputLocNm.val('')
    }
  })
}
//권역

//권역
function addDomainCdChangeEvent(id, dcCd) {
  var inputDomainCd = $('#' + id + 'Cd')
  var inputDomainNm = $('#' + id + 'Nm')
  var tempInputCd
  var tempInputNm
  inputDomainCd.on('change', function (e) {
    var jsonObject = {
      doaminCd: $('#' + id + 'Cd').val(),
      dcCd: dcCd,
    }
    var jsonStr = JSON.stringify(jsonObject)

    if (inputDomainCd.val().trim().length != 0) {
      App.prcsStart()
      $.ajax({
        url: '/ctrl/common/listDomainPop',
        type: 'POST',
        datatype: 'JSON',
        contentType: 'application/json;  charset=utf-8',
        data: jsonStr,
        success: function (data) {
          App.prcsEnd()
          var dataCheck = data.dt_grid
          //검색결과 하나
          if (dataCheck.length == 1) {
            inputDomainCd.val(dataCheck[0].DOMAIN_CD)
            inputDomainNm.val(dataCheck[0].DOMAIN_DETAIL_NM)
            //검색결과 하나가 아닐때, 팝업이 떠있지 않은 상태
          } else if (
            dataCheck.length != 1 &&
            $('modalDomainPopup').length == 0
          ) {
            PopApp.paragonOpenPopup({
              ajaxUrl: '/ctrl/common/domainPop',
              data: jsonObject,
              id: 'modalDomainPopup',
              width: '550',
              btnName: '수정',
              domainId: 'PWMCM116Q_P1',
              onload: function (modal) {
                modal.show()
              },
              callback: function (rowData) {
                $('#' + id + 'Cd').val(rowData.DOMAIN_CD)
                $('#' + id + 'Nm').val(rowData.DOMAIN_DETAIL_NM)
              },
            })
          }
        },
      })
    } else {
      inputDomainNm.val('')
    }
  })
}

var checkFlag = true
var url
var popUrl
var popId
var popDomainId
var jsonStr
var callBack
function setAjaxParam(client, target, flag) {
  var inputClientCd = $('#' + client + 'Cd')
  var inputClientNm = $('#' + client + 'Nm')
  var targetCd = $('#' + target + 'Cd')
  var targetNm = $('#' + target + 'Nm')
  var jsonObject

  if ('SUPPLIER' == flag) {
    jsonObject = {
      searchClientCd: inputClientCd.val(),
      searchSupplierCd: targetCd.val(),
    }
    callBack = function (data) {
      $('#' + target + 'Cd').val(data.SUPPLIER_CD)
      $('#' + target + 'Nm').val(data.SUPPLIER_NM)
    }
    //        callBack ={
    //                "SUPPLIER_CD" :target + "Cd",
    //                "SUPPLIER_NM" :target + "Nm"
    //        };
    url = '/ctrl/common/supplierDirectSearch'
    popUrl = '/ctrl/common/supplierPop'
    popId = 'modalSupplierPopup'
    popDomainId = 'PWMCM106Q_P1'
    errMsg = '해당 공급처는 존재하지 않습니다.'
  } else if ('STORE' == flag) {
    jsonObject = {
      searchClientCd: inputClientCd.val(),
      searchStoreCd: targetCd.val(),
    }
    callBack = function (data) {
      $('#' + target + 'Cd').val(data.STORE_CD)
      $('#' + target + 'Nm').val(data.STORE_NM)
    }
    //        callBack ={
    //                "STORE_CD" :target + "Cd",
    //                "STORE_NM" :target + "Nm"
    //        };
    url = '/ctrl/common/storeDirectSearch'
    popUrl = '/ctrl/common/storePop'
    popId = 'modalStorePopup'
    popDomainId = 'PWMCM107Q_P1'
    errMsg = '해당 배송처는 존재하지 않습니다.'
  } else if ('SET_ITEM' == flag) {
    jsonObject = {
      searchClientCd: inputClientCd.val(),
      searchSetItemCd: targetCd.val(),
    }
    callBack = function (data) {
      $('#' + target + 'Cd').val(data.SET_ITEM_CD)
      $('#' + target + 'Nm').val(data.SET_ITEM_NM)
    }
    //        {
    //                "SET_ITEM_CD" :target + "Cd",
    //                "SET_ITEM_NM" :target + "Nm"
    //        };
    url = '/ctrl/common/setItemDirectSearch'
    popUrl = '/ctrl/common/setItemPop'
    popId = 'modalSetItemPopup'
    popDomainId = 'PWMCM112Q_P1'
    errMsg = '해당 세트아이템은 존재하지 않습니다.'
  } else if ('ITEM' == flag) {
    jsonObject = {
      searchClientCd: inputClientCd.val(),
      searchItemCd: targetCd.val(),
    }
    callBack = function (data) {
      $('#' + target + 'Cd').val(data.ITEM_CD)
      $('#' + target + 'Nm').val(data.ITEM_NM)
    }
    //        callBack ={
    //                "ITEM_CD" :target + "Cd",
    //                "ITEM_NM" :target + "Nm"
    //        };
    url = '/ctrl/common/itemDirectSearch'
    popUrl = '/ctrl/common/itemPop'
    popId = 'modalItemPopup'
    popDomainId = 'PWMCM111Q_P1'
    errMsg = '해당 아이템은 존재하지 않습니다.'
  } else if ('RSTORE' == flag) {
    jsonObject = {
      searchStoreCd: targetCd.val(),
    }
    callBack = function (data) {
      $('#' + target + 'Cd').val(data.RSTORE_CD)
      $('#' + target + 'Nm').val(data.RSTORE_NM)
    }
    //        callBack ={
    //                "STORE_CD" :target + "Cd",
    //                "STORE_NM" :target + "Nm"
    //        };
    url = '/ctrl/common/rstoreDirectSearch'
    popUrl = '/ctrl/common/rStorePop'
    popId = 'modalRStorePopup'
    popDomainId = 'PWMMS107E_P3'
    errMsg = '해당 배송처는 존재하지 않습니다.'
  }
  jsonStr = JSON.stringify(jsonObject)
}
function addCdChangeEvent(client, secondInput, flag, callbackFunc) {
  var inputClientCd = $('#' + client + 'Cd')
  var inputClientNm = $('#' + client + 'Nm')
  var secondCd = $('#' + secondInput + 'Cd')
  var secondNm = $('#' + secondInput + 'Nm')
  var cdKey = flag + '_CD'
  var nmKey = flag + '_NM'
  //    var errMsg;

  secondCd.on('change', function (e) {
    setAjaxParam(client, secondInput, flag)
    //입력값이 있는 경우

    if (secondCd.val().trim().length != 0) {
      $.ajax({
        url: url,
        type: 'POST',
        datatype: 'JSON',
        contentType: 'application/json;  charset=utf-8',
        data: jsonStr,
        success: function (data) {
          App.prcsEnd()
          var dataCheck = data.dt_grid
          //결과가 하나일때
          if (dataCheck.length == 1) {
            secondCd.val(dataCheck[0].CD)
            secondNm.val(dataCheck[0].CD_NM)
            //결과가 하나가 아닐때
          } else if (dataCheck.length != 1 && $('#' + popId).length == 0) {
            //focusout 과 중복 발생 하지 않도록 설정되는 플래그
            if (checkFlag) {
              checkFlag = false
              PopApp.paragonOpenPopup({
                ajaxUrl: popUrl,
                id: popId,
                width: '550',
                domainId: popDomainId,
                data: {
                  paramCd: secondCd.val(),
                  clientCd: inputClientCd.val(),
                },
                onload: function (modal) {
                  //                                    App.setElIds(callBack);
                  modal.show()
                },
                callback: callBack,
              })
            }
          }
        },
      })
      //입력값이 있는 경우
    } else {
      secondNm.val('')
      secondCd.val('')
    }

    if (callbackFunc != undefined) callbackFunc()
  })

  secondCd.bind('focusout', function (e) {
    setAjaxParam(client, secondInput, flag)
    if (secondCd.val().trim().length != 0) {
      $.ajax({
        url: url,
        type: 'POST',
        datatype: 'JSON',
        contentType: 'application/json;  charset=utf-8',
        data: jsonStr,
        success: function (data) {
          App.prcsEnd()
          var dataCheck = data.dt_grid
          if (dataCheck.length == 1) {
            secondCd.val(dataCheck[0].CD)
            secondNm.val(dataCheck[0].CD_NM)
          } else {
            if (checkFlag && $(popDomainId) == null) {
              PopApp.paragonOpenPopup({
                ajaxUrl: popUrl,
                id: popId,
                width: '550',
                domainId: popDomainId,
                data: {
                  paramCd: secondCd.val(),
                  clientCd: inputClientCd.val(),
                },
                onload: function (modal) {
                  App.setElIds(callBack)
                  modal.show()
                },
              })
            } else {
              checkFlag = true
            }
          }
        },
      })
    } else {
      secondNm.val('')
      secondCd.val('')
    }
  })
}

//코드 삭제 시 이름 제거 이벤트
function addClearEvent(id) {
  var inputCd = $('#' + id + 'Cd')
  var inputNm = $('#' + id + 'Nm')
  inputCd.on('change', function (e) {
    if (inputCd.val().trim().length == 0) {
      inputNm.val('')
    }
  })
}

/********************************************************************
 * JQGrid AddRow 시  *_BOX_QTY, *_EA_QTY DEFAULT 0 입력
 * Since   : 2017-10-12
 * 작성자  : Kim Seon Ho
 * 수정내역:
 ********************************************************************/
function fnAddRowQtyDefault(inputGrid) {
  var idx = inputGrid.getRowData() //선택한 Row 정보
  var ids = inputGrid.jqGrid('getDataIDs') //JQGrid INDEX값
  var count = 0

  if (ids.length <= 0) {
    return false
  } else {
    for (var i = 0; i < ids.length; i++) {
      var rowdata = inputGrid.getRowData(ids[i])
      if ($('input[id$=_QTY]')) {
        $('input[id$=_QTY]').val(0)
      }
    }
  }
}

/**
 * 프로젝트 내 사용되는 붙여넣기 키, 마우스 이벤트 처리
 * 1. 그리드내 허용범위(지정한 maxlength이상 입력되는 값 처리)
 * */
var ctrlDown = false,
  ctrlKey = 17,
  cmdKey = 91,
  vKey = 86,
  cKey = 67

$(document)
  .keydown(function (e) {
    if (e.keyCode == ctrlKey && e.keyCode == cKey && e.keyCode == vKey)
      e.trigger('keyup')
  })
  .keyup(function (e) {
    if (e.keyCode == ctrlKey && e.keyCode == cKey && e.keyCode == vKey)
      e.trigger('keyup')
  })
$('input').bind('input paste', function () {
  $(this).trigger('keyup')
})
/* 끝 */

/**
 * 프로그램, 팝업 프로그램의 고유 아이디 찾기 및 반환
 * 1. 하드코딩 제거 (프로그램명, 탭명 ex) $('#main-tab-id-123').val() )
 * 2. Grid 내 Label 의 Domain Value (한글명) 이용
 * 3. 열려있는(활성화, 포커스) Tab 안에서만 (적용하기) 공통으로 사용되는 Attr(el, class) 을 Customizing.
 * */
/* 탭 아이디 찾기 */
function fnFindTabId($this) {
  return $('#' + $this.closest('div[id^=main-tab-id-]').prop('id'))
}
/* 탭 아이디의  span 명 찾기 */
function fnFindTabsSpanText($this, domainId) {
  return $('#' + $this.closest('div[id^=main-tab-id-]').prop('id'))
    .find($('span[data-domain-id=' + domainId + ']'))
    .text()
}
/* 팝업 아이디의 span 명 찾기 */
function fnFindPopupSpanText($this, domainId) {
  return $this.find($('span[data-domain-id=' + domainId + ']')).text()
}

/**
 * 바이트수 반환
 * 1. 유효성검사(validation) 으로 사용 할 text의 byte 확인
 *
 * @param el : tag jquery object
 * @returns {Number}
 *
 * --> grid, 프로그램 로딩시 사용되는 소스에 포함되어함.
 */
function getByteLength(str) {
  var len = 0
  for (var i = 0; i < str.length; i++) {
    str.charCodeAt(i) > 255 ? (len += 3) : len++
  }
  return len
}

function gridTextLengthLimit(el, e, limit) {
  var text = $(el).val()
  var textByte = getByteLength(text)
  if (textByte > limit) {
    e.preventDefault()
    e.stopPropagation()
    do {
      text = text.substr(0, text.length - 1)
      textByte = getByteLength(text)
    } while (textByte > limit)
    $(el).val(text)
    $(el).trigger('blur').trigger('focus')
    return false
  }
  return true
}
function gridIntLengthLimit(el, e, limit) {
  var number = $(el).val()
  var numberStr = number.toString()
  var flag = number.indexOf('.')

  if (flag == 0) {
    //float
  } else if (flag == -1) {
    //int
    e.preventDefault()
    e.stopPropagation()
    if (number.length > limit) {
      do {
        number = parseInt(numberStr.substr(0, numberStr.length - 1))
      } while (number.length > limit)
      $(el).val(number)
      $(el).trigger('blur').trigger('focus')
    }
  }
}

/**
 * RSA 암호화 처리
 * */
var WMSUtil = (function () {
  return {
    //#보안 #암호
    RSAgetKey: function () {
      var returnData = undefined
      $.ajax({
        url: '/ctrl/sign/getKey',
        type: 'POST',
        dataType: 'json',
        async: false,
        success: function (data) {
          returnData = data
        },
        error: function (e, x, o) {
          alert(e + ': ' + x + ': ' + o)
        },
      })
      return returnData
    },
    //[Fn] 스크립트 암호키 생성
    generateKey: function () {
      var time = new Date().getTime()
      var random = Math.floor(65536 * Math.random())
      return (time * random).toString()
    },
    encryptTEA: function (k, text) {
      //[Fn] TEA키 암호화
      return Tea.encrypt(text, k)
    },
    //[Fn] RSA 암호화
    encryptRSA: function (m, e, text) {
      var rsa = new RSAKey()
      rsa.setPublic(m, e)
      return rsa.encrypt(text)
    },
    getEKey: function (data) {
      var gKey = WMSUtil.generateKey()
      var RSAkey = WMSUtil.RSAgetKey()

      var rData = {}
      $.each(data, function (key, value) {
        rData[key] = WMSUtil.encryptTEA(gKey, value)
      })

      var RSAdata = WMSUtil.RSAgetKey()
      var eKey = WMSUtil.encryptRSA(
        RSAdata.publicKeyM,
        RSAdata.publicKeyE,
        gKey
      )

      rData['eKey'] = eKey
      return rData
    },
    //#레포트 #REPORT
    fnReportProgCheck: function (rGrid, rNo, rProg) {
      var selId = rGrid.getGridParam('selarrrow') //선택한 Row 정보
      var ids = rGrid.jqGrid('getDataIDs') //JQGrid INDEX값
      var errText = ''
      var cnt = 0

      //선택 체크
      if (selId.length == 0) {
        Util.alert('MSG_COM_VAL_057') //선택된 행이 없습니다.
        return false
      }

      //데이터 진행상태 확인
      $.each(selId, function (i, v) {
        //row의 index와 JQGrid INDEX 비교

        if (rGrid.getRowData(ids[i]).IB_PROG_ST_CD != rProg) {
          //INDEX의 입고진행상태확인
          if (cnt != 0) dat += ', '
          errText += rGrid.getRowData(ids[i]).rNo
          cnt++
        }
      })

      if (count > 0) {
        //입고진행상태 아닌 String 값 alert
        Util.alert('MSG_INRI_ERR_013', errText) //입고번호 [ {0} ]은 입하예정상태가 아닙니다.
        return false
      }
      return true
    },
    //레포트 PDF 실행
    fnReportView: function (rUrl, rGrid, rNo, rProg, rData) {
      //ajaxURL, gridName, ProgStCd

      if (!WMSUtil.fnReportProgCheck(rGrid, rNo, rProg)) return false //validation

      var jsonStr = JSON.stringify(
        JSON.parse(grid.getSelectedJsonData('dt_data', rData))
      )
      var dbClickFlag = false

      if (!dbClickFlag) {
        App.prcsStart()
        $.ajax({
          url: rUrl,
          data: jsonStr,
          type: 'POST',
          datatype: 'JSON',
          cache: false,
          contentType: 'application/json; charset=utf-8',
          success: function (data) {
            var newPopReport = window.open('about:blank')
            newPopReport.location.href = data.fileName
          },
          complete: function () {
            App.prcsEnd()
            dbClickFlag = true
          },
        })
      }
    },
    //레포트 PDF 다운로드

    //자동검색 기능
    fnAutoSearch: function () {},
    //현재날짜 YYYY-MM-DD
    LocalDate: function (monFlag, dayFlag) {
      var now = new Date()
      if ($.isNumeric(monFlag)) {
        now.setMonth(now.getMonth() + monFlag)
      }
      if ($.isNumeric(dayFlag)) {
        now.setDate(now.getDate() + dayFlag)
      }
      var year = now.getFullYear()
      var mon =
        now.getMonth() + 1 > 9
          ? '' + (now.getMonth() + 1)
          : '0' + (now.getMonth() + 1)
      var day = ''
      if (monFlag == 'first') {
        day = '01'
      } else if (monFlag == 'last') {
        day = new Date(now.getYear(), now.getMonth() + 1, '').getDate()
      } else {
        day = now.getDate() > 9 ? '' + now.getDate() : '0' + now.getDate()
      }

      return year + '-' + mon + '-' + day
    },

    fnDateSetting: {
      //yyyy-mm-dd -> yyyyMMdd
      //1. data 미존재 시 ''반환
      //2. data 존재 유효성검사
      //3. 유효성검사 pass 시 data형식으로 변환
      //2024.08.28 TMS 추가, 날짜형식인지 확인(yyyy-mm-dd)
      chkYyyymmdd: function (data) {
        if (!data) return ''
        var reg = /[0-9]{4}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyy-MM-dd;
        return reg.test(data)
      },
      yyyymmdd: function (data) {
        if (!data) return ''
        var reg = /[0-9]{4}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyy-MM-dd;
        if (!reg.test(data)) {
          alert('날짜형식에 맞게 입력해주세요.')
          return data
        }
        var str = new Date(data).format('yyyyMMdd').trim()
        return str
      },
      yymmdd: function (data) {
        if (!data) return ''
        var reg = /[0-9]{4}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyy-MM-dd;
        if (!reg.test(data)) {
          alert('날짜형식에 맞게 입력해주세요.')
          return data
        }
        var str = new Date(data).format('yyMMdd').trim()
        return str
      },
      //yyyy-mm-dd -> MMddyyyy
      mmddyyyy: function (data) {
        if (!data) return ''
        var reg = /[0-9]{4}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyy-MM-dd;
        if (!reg.test(data)) {
          alert('날짜형식에 맞게 입력해주세요.')
          return data
        }
        var str = new Date(data).format('MMddyyyy').trim()
        return str
      },
      //yyyy-mm-dd -> MMddyy
      mmddyy: function (data) {
        if (!data) return ''
        var reg = /[0-9]{4}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyy-MM-dd;
        if (!reg.test(data)) {
          alert('날짜형식에 맞게 입력해주세요.')
          return data
        }
        var str = new Date(data).format('MMddyy').trim()
        return str
      },
      //yyyy-mm-dd -> MMdd
      mmdd: function (data) {
        if (!data) return ''
        var reg = /[0-9]{4}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyy-MM-dd;
        if (!reg.test(data)) {
          alert('날짜형식에 맞게 입력해주세요.')
          return data
        }
        var str = new Date(data).format('MMdd').trim()
        return str
      },
      //yyyy-mm-dd -> yyyyMMdd hhmmss
      yyyymmddhhmmss: function (data) {
        if (!data) return ''
        //            	var reg = /[0-9]{4}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/; //yyyy-MM-dd;
        //                if(!reg.test(data)) {
        //                    alert('날짜형식에 맞게 입력해주세요.');
        //                    return data;
        //                }
        var str = new Date(data).format('yyyyMMdd hhmmss').trim()
        return str
      },
      //yyyy-mm-dd -> yyyyMMdd hhmmss
      yyyy_mm_dd: function (data) {
        if (!data) return ''
        var newDate = ''
        var reg = /[0-9]{4}(0[1-9]|1[0-2])(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyyMMdd;
        if (!reg.test(data)) {
          return data
          //CRUD 일때 alert함. 현재는 Data그대로 사용
        } else {
          var yyyy = data.substring(0, 4)
          var mm = data.substring(4, 6)
          var dd = data.substring(6, 8)
          newDate = [yyyy, mm, dd].join('-')
        }

        var str = new Date(newDate).format('yyyy-MM-dd').trim()
        return str
      },
      yyyymm: function (data) {
        if (!data) return ''
        var reg = /[0-9]{4}-(0[1-9]|1[0-2])/ //yyyy-MM-dd;
        if (!reg.test(data)) {
          alert('날짜형식에 맞게 입력해주세요.')
          return data
        }
        var str = new Date(data).format('yyyyMM').trim()
        return str
      },
    },
    fnTagYmdSetting: function (t, d, f) {
      // programCommonName, Default Value : YN, From~To: Yn
      $('#' + t + 'S' + 'Hid').change(function () {
        $('#' + t + 'Fr').val($(this).val())
      })
      if (d) {
        $('#' + t + 'S')
          .datepicker('setDate', new Date())
          .css('margin-left', '-3px')
          .css('margin-top', '-3px;')
      } else {
        $('#' + t + 'S')
          .datepicker()
          .css('margin-left', '-3px')
          .css('margin-top', '-3px;')
      }
      $('#' + t + 'Fr').on('blur change', function () {
        var reg = /([0-9]{4})-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyy-MM-dd;
        var reg2 = /([0-9]{4})(0[1-9]|1[0-2])(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyyMMdd;
        if ($(this).val() != '' && reg2.test($(this).val())) {
          $(this).val(WMSUtil.fnDateSetting.yyyy_mm_dd($(this).val()))
        } else if ($(this).val() != '' && !reg.test($(this).val())) {
          alert('날짜형식에 맞게 입력해주세요.')
          $(this).val('').focus()
          return false
        }
      })

      if (f) {
        $('#' + t + 'E' + 'Hid').change(function () {
          $('#' + t + 'To').val($(this).val())
          var reg = /[0-9]{4}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyy-MM-dd;
          if (!reg.test($('#' + t + 'Fr').val())) {
            alert('날짜형식에 맞게 입력해주세요.')
            return $('#' + t + 'To').empty()
          }
        })
        if (d) {
          $('#' + t + 'E')
            .datepicker('setDate', new Date())
            .css('margin-left', '-3px')
            .css('margin-top', '-3px;')
        } else {
          $('#' + t + 'E')
            .datepicker()
            .css('margin-left', '-3px')
            .css('margin-top', '-3px;')
        }
        $('#' + t + 'To').on('blur change', function () {
          var reg = /[0-9]{4}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyy-MM-dd;
          var reg2 = /([0-9]{4})(0[1-9]|1[0-2])(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyyMMdd;
          if ($(this).val() != '' && reg2.test($(this).val())) {
            $(this).val(WMSUtil.fnDateSetting.yyyy_mm_dd($(this).val()))
          } else if ($(this).val() != '' && !reg.test($(this).val())) {
            alert('날짜형식에 맞게 입력해주세요.')
            $(this).val('').focus()
            return false
          }
        })
      }
    },

    fnTagYmdSetting2: function (t, d, f) {
      // programCommonName, Default Value : YN, From~To: Yn
      $(t + 'S' + 'Hid').change(function () {
        $(t + 'Fr').val($(this).val())
      })
      if (d) {
        $(t + 'S')
          .datepicker('setDate', new Date())
          .css('margin-left', '-3px')
          .css('margin-top', '-3px;')
      } else {
        $(t + 'S')
          .datepicker()
          .css('margin-left', '-3px')
          .css('margin-top', '-3px;')
      }
      $(t + 'Fr').on('blur change', function () {
        var reg = /([0-9]{4})-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyy-MM-dd;
        var reg2 = /([0-9]{4})(0[1-9]|1[0-2])(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyyMMdd;
        if ($(this).val() != '' && reg2.test($(this).val())) {
          $(this).val(WMSUtil.fnDateSetting.yyyy_mm_dd($(this).val()))
        } else if ($(this).val() != '' && !reg.test($(this).val())) {
          alert('날짜형식에 맞게 입력해주세요.')
          $(this).val('').focus()
          return false
        }
      })

      if (f) {
        $(t + 'E' + 'Hid').change(function () {
          $(t + 'To').val($(this).val())
          var reg = /[0-9]{4}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyy-MM-dd;
          if (!reg.test($(t + 'Fr').val())) {
            alert('날짜형식에 맞게 입력해주세요.')
            return $(t + 'To').empty()
          }
        })
        if (d) {
          $(t + 'E')
            .datepicker('setDate', new Date())
            .css('margin-left', '-3px')
            .css('margin-top', '-3px;')
        } else {
          $(t + 'E')
            .datepicker()
            .css('margin-left', '-3px')
            .css('margin-top', '-3px;')
        }
        $(t + 'To').on('blur change', function () {
          var reg = /[0-9]{4}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyy-MM-dd;
          var reg2 = /([0-9]{4})(0[1-9]|1[0-2])(0[1-9]|[1-2][0-9]|3[0-1])/ //yyyyMMdd;
          if ($(this).val() != '' && reg2.test($(this).val())) {
            $(this).val(WMSUtil.fnDateSetting.yyyy_mm_dd($(this).val()))
          } else if ($(this).val() != '' && !reg.test($(this).val())) {
            alert('날짜형식에 맞게 입력해주세요.')
            $(this).val('').focus()
            return false
          }
        })
      }
    },
    fnCheckProgramData: {
      locCd: function (data) {
        var rData = true //returnData
        $.ajax({
          url: '/ctrl/common/check/getCheckLocCnt',
          type: 'POST',
          dataType: 'json',
          data: data,
          async: false,
          cache: false,
          success: function (result) {
            if (result.stsCd == 500) {
              alert(result.msgTxt)
              rData = false
            }
          },
        })
        return rData
      },
    },

    fnCombo: {
      grid: function (groupCd) {
        var comboJson = null
        $.ajax({
          url: '/ctrl/settings/system/code/listCodeGroupComboJson',
          data: { codeGroupCd: groupCd },
          type: 'POST',
          dataType: 'json',
          async: false,
          cache: false,
          success: function (result) {
            comboJson = Util.MakeGridOptions(result)
          },
        })
        return comboJson
      },
      selectBox: function (comEl, groupCd, selectNum, dis) {
        $.ajax({
          url: '/ctrl/settings/system/code/listCodeGroupComboJson',
          data: { codeGroupCd: groupCd },
          type: 'POST',
          dataType: 'json',
          async: false,
          cache: false,
          success: function (result) {
            Util.MakeSelectOptions($('#' + comEl), result)
            if (selectNum != undefined) {
              $('#' + comEl + ' option:eq("' + selectNum + '")').prop(
                'selected',
                true
              )
            }
            if (dis != undefined && dis) {
              $('#' + comEl).attr('disabled', true)
            }
          },
        })
      },
      grid_selectBox: function (comEl, groupCd, selectNum, dis) {
        var comboJson = null
        $.ajax({
          url: '/ctrl/settings/system/code/listCodeGroupComboJson',
          data: { codeGroupCd: groupCd },
          type: 'POST',
          dataType: 'json',
          async: false,
          cache: false,
          success: function (result) {
            comboJson = Util.MakeGridOptions(result)
            Util.MakeSelectOptions($('#' + comEl), result)
            if (selectNum != undefined) {
              $('#' + comEl + ' option:eq("' + selectNum + '")').prop(
                'selected',
                true
              )
            }
            if (dis != undefined && dis) {
              $('#' + comEl).attr('disabled', true)
            }
          },
        })
        return comboJson
      },
      grid_select_rem: function (comEl, groupCd, callback) {
        var comboJson = null
        $.ajax({
          url: '/ctrl/settings/system/code/listCodeGroupComboJson',
          data: { codeGroupCd: groupCd },
          type: 'POST',
          dataType: 'json',
          async: false,
          cache: false,
          success: function (result) {
            comboJson = Util.MakeGridOptions(result)
            Util.MakeSelectOptions($('#' + comEl), result)
            if (callback != undefined) callback()
          },
        })
        return comboJson
      },

      grid_selectBox_codeOther: function (options = {}) {
        // 1) options 에서 필요한 값만 꺼내고, 나머지는 codeOthers 로 모은다
        const {
          comEl,
          groupCd,
          selectNum = null,
          dis = false,
          // 아래 두 줄로 codeOther1~codeOther5 같은 나머지 필드를 한꺼번에 모을 수 있다
          // (ES2018+ 환경에서 사용 가능)
          ...codeOthers
        } = options

        // 2) 필수 파라미터 유효성 검사
        if (!comEl || !groupCd) {
          console.error(
            'grid_selectBox_codeOther: comEl, groupCd 는 필수입니다.'
          )
          return null
        }

        // 3) AJAX 에 보낼 data 객체 구성
        const data = { codeGroupCd: groupCd }
        // codeOthers 에 담긴 모든 key/value 를 data 에 병합
        Object.keys(codeOthers).forEach((key) => {
          const val = codeOthers[key]
          // undefined 이거나 null 인 값은 제외
          if (val !== undefined && val !== null) {
            data[key] = val
          }
        })

        // 4) AJAX 호출
        let comboJson = null
        $.ajax({
          url: '/ctrl/settings/system/code/listCodeGroupOtherComboJson',
          data: data,
          type: 'POST',
          dataType: 'json',
          async: false,
          cache: false,
          success: function (result) {
            comboJson = Util.MakeGridOptions(result)
            Util.MakeSelectOptions($('#' + comEl), result)

            // selectNum 지정
            if (selectNum !== null) {
              $('#' + comEl + ' option')
                .eq(selectNum)
                .prop('selected', true)
            }
            // 비활성화 처리
            if (dis) {
              $('#' + comEl).prop('disabled', true)
            }
          },
          error: function (xhr, status, err) {
            console.error('grid_selectBox_codeOther AJAX error:', status, err)
          },
        })

        return comboJson
      },
    },
    validation: {
      //숫자만 존재
      reg_num: function (val) {
        var reg = /^[0-9]*$/g
        if (!reg.test(val)) {
          return false
        }
        return true
      },
    },
    popup: {
      //1.comEl = element, 2.thisVal = boolean, 3. clientCdVal = clientCd.val
      client: function (comEl, thisVal) {
        var thisCd = ''
        if (thisVal) thisCd = $('#' + comEl + 'Cd').val()
        PopApp.paragonOpenPopup({
          ajaxUrl: '/ctrl/common/clientPopup',
          id: 'modalClientPopup',
          width: '550',
          domainId: 'PWMCM105Q_P1',
          data: { clientCd: thisCd },
          visible: true,
          onload: function (modal) {
            var callBack = {
              CLIENT_CD: comEl + 'Cd',
              CLIENT_NM: comEl + 'Nm',
            }
            App.setElIds(callBack)
            modal.show()
          },
        })
      },
      //회원사(고객사) 선택 후 settings의 callback등을 전달 하기 위해 추가 ( 후처리 용, 고객사 변경시 고객사와 관련된 배송처, 공급처 등을 초기화 하기 위해서)
      callClientPopWithOption: function (comEl, clientCd, settings) {
        var thisCd = ''
        if (clientCd) thisCd = $('#' + comEl + 'Cd').val()
        let options = $.extend(
          {
            ajaxUrl: '/ctrl/common/clientPopup',
            id: 'modalClientPopup',
            width: '550',
            domainId: 'PWMCM105Q_P1',
            data: { clientCd: thisCd },
            visible: true,
            onload: function (modal) {
              modal.show()
            },
          },
          settings
        )
        PopApp.paragonOpenPopup(options)
      },
      supplier: function (comEl, thisVal, client) {
        var thisCd = ''
        if (thisVal) thisCd = $('#' + comEl + 'Cd').val()

        //회원사 client 가 설정되었는데, 값이 없을때,
        console.log(client, comEl)
        if (client != undefined) {
          var clientCdVal = $('#' + client + 'Cd').val()
          if (
            clientCdVal == null ||
            clientCdVal == undefined ||
            clientCdVal == ''
          ) {
            Util.alert('MSG_MST_VAL_026') //회원사코드 항목은 필수 입력입니다.
            return
          }
        }

        PopApp.paragonOpenPopup({
          ajaxUrl: '/ctrl/common/supplierPop',
          id: 'modalSupplierPopup',
          width: '550',
          domainId: 'PWMCM106Q_P1',
          data: {
            clientCd: $('#' + client + 'Cd').val(),
            supplierCd: thisCd,
          },
          visible: true,
          onload: function (modal) {
            var callBack = {
              SUPPLIER_CD: comEl + 'Cd',
              SUPPLIER_NM: comEl + 'Nm',
            }
            App.setElIds(callBack)
            modal.show()
          },
        })
      },
      store: function (comEl, thisVal, client) {
        var thisCd = ''
        if (thisVal) thisCd = $('#' + comEl + 'Cd').val()
        PopApp.paragonOpenPopup({
          ajaxUrl: '/ctrl/common/storePop',
          id: 'modalStorePopup',
          width: '550',
          domainId: 'PWMMS107E_P2',
          data: {
            clientCd: $('#' + client + 'Cd').val(),
            storeCd: thisCd,
          },
          visible: true,
          onload: function (modal) {
            console.log(comEl.replace('Store', 'Rstore'))
            var callBack = {
              STORE_CD: comEl + 'Cd',
              STORE_NM: comEl + 'Nm',
              RSTORE_CD: comEl.replace('Store', 'RStore') + 'Cd',
              RSTORE_NM: comEl.replace('Store', 'RStore') + 'Nm',
            }
            App.setElIds(callBack)
            modal.show()
          },
        })
      },
      ostore: function (comEl, thisVal, client) {
        var thisCd = ''
        if (thisVal) thisCd = $('#' + comEl + 'Cd').val()
        PopApp.paragonOpenPopup({
          ajaxUrl: '/ctrl/common/oStorePop',
          id: 'modalOStorePopup',
          width: '550',
          domainId: 'PWMMS107E_P4',
          data: {
            clientCd: $('#' + client + 'Cd').val(),
            storeCd: thisCd,
          },
          visible: true,
          onload: function (modal) {
            console.log(comEl.replace('Store', 'Rstore'))
            var callBack = {
              OSTORE_CD: comEl + 'Cd',
              OSTORE_NM: comEl + 'Nm',
              RSTORE_CD: comEl.replace('Store', 'RStore') + 'Cd',
              RSTORE_NM: comEl.replace('Store', 'RStore') + 'Nm',
            }
            App.setElIds(callBack)
            modal.show()
          },
        })
      },
      rstore: function (comEl, thisVal, client) {
        var thisCd = ''
        if (thisVal) thisCd = $('#' + comEl + 'Cd').val()
        PopApp.paragonOpenPopup({
          ajaxUrl: '/ctrl/common/rStorePop',
          id: 'modalRStorePopup',
          width: '1200',
          domainId: 'PWMMS107E_P3',
          data: {
            clientCd: $('#' + client + 'Cd').val(),
            storeCd: thisCd,
          },
          visible: true,
          onload: function (modal) {
            var callBack = {
              RSTORE_CD: comEl + 'Cd',
              RSTORE_NM: comEl + 'Nm',
            }
            App.setElIds(callBack)
            modal.show()
          },
        })
      },
      item: function (comEl, thisVal, client) {
        var thisCd = ''
        if (thisVal) thisCd = $('#' + comEl + 'Cd').val()
        PopApp.paragonOpenPopup({
          ajaxUrl: '/ctrl/common/itemPop',
          id: 'modalItemPopup',
          width: '550',
          domainId: 'PWMCM111Q_P1',
          data: {
            clientCd: $('#' + client + 'Cd').val(),
            itemCd: thisCd,
          },
          visible: true,
          onload: function (modal) {
            var callBack = {
              ITEM_CD: comEl + 'Cd',
              ITEM_NM: comEl + 'Nm',
            }
            App.setElIds(callBack)
            modal.show()
          },
        })
      },
      rtxNo: function (comEl, thisVal, data) {
        var thisCd = ''
        if (thisVal) thisCd = $('#' + comEl + 'Cd').val()
        PopApp.paragonOpenPopup({
          ajaxUrl: '/ctrl/common/rtxNoPop',
          id: 'modalRtxNoPopup',
          width: '550',
          domainId: 'PWMIF101Q_P1',
          data: {
            rtxNo: thisCd,
            clientCd: data.clientCd,
            rtxObjCd: data.rtxObjCd,
            rtxMappNo: data.rtxMappNo,
            receiveYmd: data.receiveYmd,
            dynamicTableName: data.dynamicTableName,
          },
          visible: true,
          onload: function (modal) {
            var callBack = {
              RTX_NO: 'rtxNo',
              FILE_NM: 'fileNm',
            }
            App.setElIds(callBack)
            modal.show()
          },
        })
      },
      area: function (comEl, thisVal, dc) {
        var thisCd = ''
        if (thisVal) thisCd = $('#' + comEl + 'Cd').val()
        PopApp.paragonOpenPopup({
          ajaxUrl: '/ctrl/common/areaPopup',
          id: 'modalAreaPopup',
          width: '550',
          domainId: 'PWMCM111Q_P1',
          data: {
            dcCd: $('#' + dc + 'Cd').val(),
            areaCd: $('#' + comEl + 'Cd').val(),
          },
          visible: true,
          onload: function (modal) {
            var callBack = {
              AREA_CD: comEl + 'Cd',
              AREA_NM: comEl + 'Nm',
            }
            App.setElIds(callBack)
            modal.show()
          },
        })
      },
      //        	pallet : function(comEl, f){
      //                PopApp.paragonOpenPopup({
      //                    ajaxUrl : "/ctrl/common/palletPop",
      //                    id : "modalPalletPopup",
      //                    width : "550",
      //                    btnName : "수정",
      //                    domainId : "PWMCM114Q_P1",
      //                    onload : function(modal) {
      //                        modal.show();
      //                    },
      //                    callback : function(data){
      //                        $ibPutwDGrid.setCell("PLT_ID",data.PLT_ID,rowid);
      //                    }
      //                });
      //        	}
    },
    //function End
  }
})()

/*
 * VALIDATOR
 * */
//영문 입력, CODE
/*function fnValiOnlyEng(el){
    var check = /[^A-Za-z\s]/;
    if(check.test($(el).val())){
        Util.alert('MSG_COM_VAL_078'); //영문만 입력 할 수 있습니다.
        $(el).val('');
        return false;
    }
    return true;
}
//한글 제외 입력, CODE
function fnValiExHan(el){
    var check = /^[ㄱ-ㅎ|ㅏ-ㅣ|가-힣]g/;
    if(check.test($(el).val())){
        Util.alert('MSG_COM_VAL_079'); //영문과 숫자만 입력 할 수 있습니다.
        $(el).val('');
        return false;
    }
    return true;
}



//Null or '' 여부
function fnValiIsNull(el){
    var check = '';
    if($(el).val() == check){
        return false;
    }
    return text;
}
//이메일형식
function fnValiEmail(el){
    var check = /^[0-9a-zA-Z]([-_.]?[0-9a-zA-Z])*@[0-9a-zA-Z]([-_.]?[0-9a-zA-Z])*.[a-zA-Z]{2,3}$/i;
    if(!check.test($(el).val())){
        return false;
    }
    return true;
}
//전화번호 형식
function fnValiTel(el){
    var check = /^\d{2,3}-\d{3,4}-\d{4}$/;
//    var check = /^01([0|1|6|7|8|9]?)-?([0-9]{3,4})-?([0-9]{4})$/;
    if(!check.test($(el).val())){
        return false;
    }
    return true;
}
*/

export default WMSUtil
