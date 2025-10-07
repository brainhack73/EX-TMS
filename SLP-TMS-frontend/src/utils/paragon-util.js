(function($) {
    $.ajaxSetup({
         global: false
        ,timeout: 30000
        ,beforeSend : function(xhr){
            xhr.setRequestHeader("AjaxType", "paragon");
            xhr.setRequestHeader("proCd", "PC0001");
        }
    });

	$.fn.enterEvent = function(data) {
	    $(this).keydown(function(event) {
	        if (event.keyCode == 13) {
	            event.preventDefault()
	            data.callBack($(this).val());
	        }
	    });
	};


    String.prototype.comma = function() {
//      var temp = this.replace(/\,/g, "");
        temp = (this == "") ? "" : (parseInt(this.replace(/\,/g, "")) + "");
        var zeroDel = temp.replace(/\B(?=(\d{3})+(?!\d))/g, ',');
        return zeroDel;
    };

    /**
     * @함수명: uncomma
     * @작성일: 2014. 9. 29.
     * @작성자: 김진호
     * @설명: 콤마제거
     * @param :
     *            seq
     */
    String.prototype.uncomma = function() {
        var temp = this.replace(/\,/g, "");
        return temp;
    };
    String.prototype.strCamel = function() {
        return this.toLowerCase().replace(/(\_[a-z])/g, function(arg){
            return arg.toUpperCase().replace('_','');
        });
    };


    /**
     * @함수명: textMoney
     * @작성일: 2014. 9. 29.
     * @작성자: 김진호
     * @설명: 금액을 한글로 변경
     * @param String
     */
    Number.prototype.textMoney = function() {
        if (this == 0){
            return '영';
        }
        var phonemic = [ '', '일', '이', '삼', '사', '오', '육', '칠', '팔', '구' ];
        var unit = [ '', '', '십', '백', '천', '만', '십만', '백만', '천만', '억', '십억',
                '백억', '천억', '조', '십조', '백조' ];
        var ret = '';
        var part = new Array();
        for (var x = 0; x < String(this).length; x++)
            part[x] = String(this).substring(x, x + 1);
        for (var i = 0, cnt = String(this).length; cnt > 0; --cnt, ++i) {
            p = phonemic[part[i]];
            p += (p) ? (cnt > 4 && phonemic[part[i + 1]]) ? unit[cnt].substring(0, 1) : unit[cnt] : '';
            ret += p;
        }
        return ret;
    };

    /**
     * @함수명: getLocalDate
     * @작성일: 2014. 9. 29.
     * @작성자: 김진호
     * @설명: 오늘날짜 localDate
     * @param mon(-1 : 1달전 , 4 : 4달후)
     */
    function getLocalDate(mon) {
        if(mon == "" || mon === null || mon === undefined){
            mon = 0;
        }
        var now = new Date();
        now.setMonth(now.getMonth() + mon);
        var year = now.getFullYear();
        var mon = (now.getMonth() + 1) > 9 ? '' + (now.getMonth() + 1) : '0'
                + (now.getMonth() + 1);
        var day = now.getDate() > 9 ? '' + now.getDate() : '0' + now.getDate();

        return year + '-' + mon + '-' + day;
    }
    //모든 공백제거
    String.prototype.atrim = function() {
        var temp = this.replace(/\ /g, "");
        return temp;
    };

    //금액
    $.fn.onlyMoney = function() {
        $(this).keydown(function() {
                if ((event.keyCode >= 48 && event.keyCode <= 57)
                        || event.keyCode == 9 || event.keyCode == 8
//                      || event.keyCode == 65 //ctrl+a
//                      || event.keyCode == 67 //ctrl+c
//                      || event.keyCode == 86 //ctrl+v
                        || (event.keyCode >= 96 && event.keyCode <= 105)
                        || (event.keyCode >= 37 && event.keyCode <= 40)
                        || (event.keyCode == 189 || event.keyCode == 109)) {
                    event.returnValue = true;
                } else if (event.keyCode == 13) {
                    event.keyCode = 9;
                } else {
                    event.preventDefault ? event.preventDefault()
                            : event.returnValue = false;
                }
            }).keyup(function() {
            var num = $(this).val().uncomma();
            $(this).val(num.toString().comma());
        });
    };
    $.fn.onlyNumber = function() {
        $(this).keydown(function() {
            if ((event.keyCode >= 48 && event.keyCode <= 57)
                    || event.keyCode == 9 || event.keyCode == 8|| event.keyCode == 13
                    || event.keyCode == 46
//                  || event.keyCode == 65 // TODO ctrl+a 컨트롤키 부분 확인
//                  || event.keyCode == 67 //ctrl+c
//                  || event.keyCode == 86 //ctrl+v
                    || (event.keyCode >= 96 && event.keyCode <= 105)
                    || (event.keyCode >= 37 && event.keyCode <= 40)) {
                event.returnValue = true;
            } else {
                event.preventDefault ? event.preventDefault()  : event.returnValue = false;
            }
        });
    };
    $.fn.onlyFloat = function() {
        $(this).keydown(function() {
             console.log(event.keyCode);
            if ((event.keyCode >= 48 && event.keyCode <= 57)
                    || event.keyCode == 9
                    || event.keyCode == 8
//                  || event.keyCode == 65 //ctrl+a
//                  || event.keyCode == 67 //ctrl+c
//                  || event.keyCode == 86 //ctrl+v
                    || (event.keyCode >= 96 && event.keyCode <= 105)
                    || (event.keyCode >= 37 && event.keyCode <= 40)
                    || (event.keyCode == 189 || event.keyCode == 109)
                    || (event.keyCode == 110 || event.keyCode == 190)) {
                if (($(this).val().length == 0 && (event.keyCode == 110 || event.keyCode == 190))
                        || ($(this).val().indexOf(".") > 0 && (event.keyCode == 110 || event.keyCode == 190))) {
                    // alert("소수점이 이미 입력되었거나 처음 임력됨");
                    event.preventDefault ? event.preventDefault(): event.returnValue = false;
                } else {
                    event.returnValue = true;
                }
            } else if (event.keyCode == 13) {
                event.keyCode = 9;
            } else {
                event.preventDefault ? event.preventDefault() : event.returnValue = false;
            }
        });
    };

    Number.prototype.fileSizeFormat = function() {

        var size = 0;
        var unit = "Byte";
        if (this < 999) {
            size = this;
        } else if (this < 999999) {
            size = this/1024;
            if ((size % 1) != 0) {
                size = size.toFixed(1);
            }
            unit = " KB";
        } else if (this < 999999999) {
            size = this/(1024*1024);
            if ((size % 1) != 0) {
                if (size < 100) {
                    size = size.toFixed(1);
                } else {
                    size = size.toFixed(0);
                }
                ;
            }
            unit = " MB";
        } else if (this < 999999999999) {
            size = this/(1024*1024*1024);
            if ((size % 1) != 0) {
                size = size.toFixed(2);
            }
            unit = " GB";
        } else if (this < 999999999999999) {
            size = this/(1024*1024*1024*1024);
            if ((size % 1) != 0) {
                size = size.toFixed(2);
            }
            unit = " TB";
        }
        return size + unit;
    };

}(jQuery));

var ParagonSession;
var Util = function () {
    "use strict";
    return {
        SessionInit: function () {
            $.ajax({
                url : "/ctrl/comm/session",
                type : "POST",
                dataType : "json",
                async:false,
                cache: false,
                success : function(result) {
                    ParagonSession = '';
                    ParagonSession =  result;
                }
            });
        },
        getSession: function () {
            return ParagonSession;
        },
        alertAjax : function(sendData, flag){
            if(flag == null){
            }else if(flag == 'alert'){
                $.ajax({
                    url         : "/ctrl/comm/alert",
                    data        : sendData,
                    type        : "POST",
                    dataType    : "json",
                    cache       : false,
                    async       : false,
                    success     : function(result) {
                        if(result.stsCd == 100){
                            alert(result.msgTxt);
                        }else{
                            alert("'"+result.msgCd+"' 코드 없음");
                        }
                    }
                });
            }else if(flag == 'confirm'){
                var returnVal;
                $.ajax({
                    url      : "/ctrl/comm/alert",
                    data     : sendData,
                    type     : "POST",
                    dataType : "json",
                    cache    : false,
                    async    : false,
                    success  : function(result) {
                        if(result.stsCd == 100){
                            returnVal = result;
                        }else{
                            return "'"+result.msgCd +"' 코드 없음";
                        }
                    }
                });
                return returnVal;
            }
        },
        alert: function (msgCd, addMsg) {
            if(!msgCd){
                alert(msgCd);
                return;
            }
            var sendData = {
                    msgCd   : msgCd
                ,   addMsg  : addMsg
            }
            Util.alertAjax(sendData, 'alert');

        },
        alertCode: function (msgCd, codeGroupCd, codeOther) {
            if(!msgCd){
                alert(msgCd);
                return;
            }
            var sendData = {
                    msgCd   : msgCd
                ,   codeGroupCd : codeGroupCd
                ,   codeOther    : codeOther
            }
            Util.alertAjax(sendData, 'alert');

        },
//        alertAddMsg2: function (msgCd, addMsg, addMsg2) {
//            if(!msgCd){
//                alert(msgCd);
//                return;
//            }
//            var sendData = {
//                    msgCd   : msgCd
//                ,   addMsg  : addMsg
//                ,   addMsg2 : addMsg2
//            }
//            Util.alertAjax(sendData, 'alert');
//
//        },
        confirm: function (msgCd) {
            if(!msgCd){
                alert(msgCd);
                return;
            }

            var sendData = {
                    msgCd   : msgCd
            }
            return Util.alertAjax(sendData, 'confirm');
        },
        getProNm : function(codeGroupCd, codeOther){
            var returnVal;
            $.ajax({
                url      : "/ctrl/comm/getProNm",
                data     : {
                        codeGroupCd : codeGroupCd
                    ,   codeOther   : codeOther
                },
                type     : "POST",
                dataType : "json",
                cache    : false,
                async    : false,
                success  : function(result) {
                    if(result.stsCd == 100){
                        returnVal = result;
                    }else{
                        return "'"+msgCd+"'코드 없음";
                    }
                }
            });
            return returnVal;
        },
       MakeSelectOptions: function (El,json,select,first) {
            if(first){
                El.html("");
                var option = $("<option value='' />");
                option.text(first)
                El.append(option);
            }
            for (var i = 0; i < json.length; i++) {
                var thisValue = json[i].VALUE;
                var thisName = json[i].NAME;
                var option = $("<option>", {value: thisValue,selected:select == thisValue});
                option.text(thisName)
                El.append(option);
            }
        },
		MakeRadioOptions: function (El,json,name,selectedValue) {
		    El.html("");
		    for (var i = 0; i < json.length; i++) {
		        var thisValue = json[i].VALUE;
		        var thisName = json[i].NAME;

		        var radio = $("<input>", {
		            type: "radio",
		            name: name,
		            value: thisValue,
		            checked: selectedValue == thisValue
		        });

		        var label = $("<label>").text(thisName);
		        label.prepend(radio);

		        El.append(label);
		    }
		},
        MakeGridOptions: function (json,firstOption) {
            var txt = "" ;
            if(firstOption || firstOption== ""){
                 txt = ":"+firstOption+";" ;
            }
            for (var i = 0; i < json.length; i++) {
                if(i > 0){
                    txt +=";";
                }
                txt +=json[i].VALUE+":"+json[i].NAME;

            }
            return txt;
        }
    };
}();

export default Util;