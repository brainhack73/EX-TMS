<template>
  <div>
    <!-- 헤더 -->
    <div>
      <ol class="breadcrumb pull-right"></ol>
      <h1 class="page-header"></h1>
    </div>

    <!-- 검색 폼 -->
    <div class="search-form clearfix">
      <form class="form-inline">
        <div class="col-md-12 d_flex_a">
          <!-- 매칭구분 -->
          <div class="col-md-3 d_flex_i">
            <span class="spanClass03 fg_0">매칭구분</span>
            <div class="input-group fg_1">
              <select
                id="rsShareMatchListShUseYn"
                class="form-control input-sm p-0 input-medium"
              >
                <option value="">전체</option>
                <!-- <option value="R">매칭대기</option> -->
                <option value="A">승인대기</option>
                <option value="S">매칭완료</option>
                <option value="E">종료</option>
              </select>
            </div>
          </div>

          <!-- 분류 -->
          <div class="col-md-3 d_flex_i">
            <span class="spanClass03 fg_0">분류</span>
            <div class="input-group fg_1">
              <select
                id="rsShareMatchListMatCd"
                class="form-control input-sm p-0 input-medium"
              >
                <option value="">전체</option>
                <option value="W">창고</option>
                <option value="C">차량</option>
                <option value="F">지게차</option>
                <option value="K">대차</option>
                <option value="P">파레트</option>
                <option value="M">인력</option>
              </select>
            </div>
          </div>

          <!-- 검색 -->
          <div class="col-md-3 d_flex_i">
            <span class="spanClass03 fg_0">검색</span>
            <input
              type="text"
              id="rsShareMatchListSearchText"
              class="form-control input-sm fg_1"
              size="20"
              placeholder="명칭, 전화번호"
            />
          </div>
        </div>

        <!-- 버튼 영역 -->
        <div class="form-group col-md-12 text-center m-t-20">
          <div class="input-group">
            <button
              id="rsShareMatchListSearchBtn"
              type="button"
              class="btn btn-sm btn-primary m-r-5"
            >
              <i class="fa fa-search"></i><i data-domain-id="SEARCH_BTN"></i>
            </button>
            <button
              id="rsShareMatchListHideBtn"
              type="button"
              class="btn btn-sm btn-info m-r-5"
            >
              <i class="fa fa-check"></i> 숨김
            </button>
            <button
              id="rsShareMatchListHideCancelBtn"
              type="button"
              class="btn btn-sm btn-info m-r-5"
            >
              <i class="fa fa-undo"></i> 숨김 해제
            </button>
          </div>
        </div>
      </form>
    </div>

    <hr class="h_bg_type" />

    <!-- 매칭 리스트 그리드 -->
    <div class="grid-wrapper">
      <table id="rsShareMatchListGrid"></table>
      <div id="rsShareMatchListGridNavi"></div>
    </div>
  </div>
</template>


<script setup>
import WMSUtil from '@/utils/wms.js'
import Util from '@/utils/paragon-util.js';
import { onMounted } from 'vue'

var RsShareMatchListApp = function() {
    "use strict";
    /************************************************
     *전역 객체 선언부 (return 상위부분에 선언해야함)
     ************************************************/
	
	//사용자 세션
	var session = Util.getSession();
	//var userType = session.s_userType;
	var userType = "test";
	// [El]프로그램 그리드
	var $rsShareMatchListGrid = $("#rsShareMatchListGrid");
	
	return {
		init: function () {
			if(userType !== "MANAGEMENT"){
		        $('#rsShareMatchListHideBtn').remove();
		        $('#rsShareMatchListHideCancelBtn').remove();
			}
			
			fnEvent();
        	
        	//fnListShareMatchGrid();
		}
	}
	
	//[Fn] 이벤트
    function fnEvent(){
		$('#rsShareMatchListSearchBtn').click(function(){
			fnSearch();
		});
        
        $("#rsShareMatchListSearchText").keydown(function(event) {
	        if (event.keyCode == 13) {
	            event.preventDefault();
	            event.stopPropagation();
	            fnSearch();
	        }
	    });
	    
	    //숨김 버튼클릭
	    $('#rsShareMatchListHideBtn').click(function(){
			if(confirm("숨김처리 하시겠습니까?")){
				fnSaveHideYn("Y");
			}
		});
	    
	    //숨김해제 버튼클릭
	    $('#rsShareMatchListHideCancelBtn').click(function(){
			if(confirm("숨김해제 하시겠습니까?")){
				fnSaveHideYn("N");
			}
		});
    }
    
    function fnSearch(){
    	var data = {
	        shUseYn : $('#rsShareMatchListShUseYn').val(),
	        matCd : $('#rsShareMatchListMatCd').val(),
	        searchTxt : $('#rsShareMatchListSearchText').val()
		};

		$rsShareMatchListGrid.paragonGridSearch(data);
    }
    
    function fnListShareMatchGrid(){
		var colNames = ['MAT_NO','SH_ID','SH_ID','공급자 ID','공급자 연락처','수요자 ID','수요자 연락처','분류','명칭',
						'사이즈','공유시작일','공유기간','진행상황','상태'];
		var colModel = [
                {editable: false,name:'MAT_NO', hidden:true},
                {editable: false,name:'MAT_CD', hidden:true},
                {editable: false,name:'SH_ID', hidden:true},
                {editable: false,name:'SUP_ID', align:"center"},
                {editable: false,name:'SUP_PHONE', align:"center"},
                {editable: false,name:'CON_ID', align:"center"},
                {editable: false,name:'CON_PHONE', align:"center"},
                {editable: false,name:'MAT_CD_NM', align:"center"},
                {editable: false,name:'SH_NM', align:"center"},
                {editable: false,name:'SH_SIZE', align:"center"},
                {editable: false,name:'SH_ST_DT', align:"center"},
                {editable: false,name:'SH_PRD_DT', align:"center"},
                {editable: false,name:'SH_USE_YN_NM', align:"center"},
                {editable: false,name:'HIDE_YN', align:"center"},
            ];
        
        if(userType !== "MANAGEMENT"){
	        colNames.pop();
	        colModel.pop();
		}
        
        $rsShareMatchListGrid.paragonGrid({
        	url				: '/ctrl/rs/share/match/listMatch',
        	rowEditable		: false,
            cellEditable	: false,
			sortable		: false,
			rownumbers		: true,
			shrinkToFit		: true,
			multiselect		: userType==='MANAGEMENT'?true:false,
			height			: '700',
			postData		: {},
            colNames		: colNames,
            colModel		: colModel,
            pager			: "#rsShareMatchListGridNavi",
            ondblClickRow: function(rowid){
				var rowData = $rsShareMatchListGrid.getRowData(rowid);
				
				localStorage.setItem('storageData', JSON.stringify(rowData));
				
				switch(rowData.MAT_CD){
					case "W" :
						$('a[href="#main-tab-id-1242"]').find('.tab_close_basic').click();
						$('#menu-id-1242').click();
					break;
					case "C" :
						$('a[href="#main-tab-id-1244"]').find('.tab_close_basic').click();
						$('#menu-id-1243').click();
					break;
					case "F" :
					case "K" :
					case "P" :
						$('a[href="#main-tab-id-1244"]').find('.tab_close_basic').click();
						$('#menu-id-1244').click();
					break;
					case "M" :
						$('a[href="#main-tab-id-1288"]').find('.tab_close_basic').click();
						$('#menu-id-1288').click();
					break;						
				}
            }
        });
	}


	function fnSaveHideYn(hideYn){
		var rowData = {
			matNo : 'MAT_NO',
			matCd : 'MAT_CD'
		}
		
		var gridData = $rsShareMatchListGrid.getSelectedJsonData("dt_match", rowData);
		
		gridData = JSON.parse(gridData);
		gridData["hideYn"] = hideYn;
		
		$.ajax({
            url : "/ctrl/rs/share/match/saveHideYn",
            data : JSON.stringify(gridData),
            type : "POST",
            dataType : "json",
            contentType: 'application/json; charset=utf-8',
            cache: false,
            success : function(data) {
                alert(data.msgTxt);
                if(data.stsCd == "200"){
					$rsShareMatchListGrid.paragonGridReload();
				}
            }
        });
	}
}();

onMounted(() => {
	RsShareMatchListApp.init();
})
</script>

<style scoped>
</style>