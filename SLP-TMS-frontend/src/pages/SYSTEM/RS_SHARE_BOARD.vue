<template>
  <div>
    <!-- 페이지 헤더 -->
    <div>
      <ol class="breadcrumb pull-right"></ol>
      <h1 class="page-header"></h1>
    </div>

    <!-- 검색 폼 -->
    <div class="search-form clearfix">
      <form class="form-inline">
        <div class="col-md-12 d_flex_a">
          <!-- 구분 -->
          <div class="col-md-3 d_flex_i">
            <span class="spanClass03 fg_0">구분</span>
            <div class="input-group fg_1">
              <select id="rsShareBoardListMatCd" class="form-control input-sm p-0 input-medium">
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

          <!-- 내용 -->
          <div class="col-md-3 d_flex_i">
            <span class="spanClass03 fg_0">내용</span>
            <input
              type="text"
              id="rsShareBoardListReqMark"
              class="form-control input-sm fg_1"
              size="20"
            />
          </div>
        </div>

        <!-- 검색 버튼 -->
        <div class="form-group col-md-12 text-center m-t-20">
          <div class="input-group">
            <button id="rsShareBoardListSearchBtn" type="button" class="btn btn-sm btn-primary m-r-5">
              <i class="fa fa-search"></i><i data-domain-id="SEARCH_BTN"> </i>
            </button>
          </div>
        </div>
      </form>
    </div>

    <hr class="h_bg_type" />

    <!-- 그리드 영역 -->
    <div class="grid-wrapper">
      <table id="rsShareBoardListGrid"></table>
      <div id="rsShareBoardListGridNavi"></div>
    </div>
  </div>
</template>


<script setup>
import WMSUtil from '@/utils/wms.js'
import { onMounted } from 'vue'

var rsShareBoardListApp = function () {
	"use strict";

	/************************************************
	 *전역 객체 선언부 (return 상위부분에 선언해야함)
	 ************************************************/

	// [El]프로그램 그리드
	var $rsShareBoardListGrid = $("#rsShareBoardListGrid");

    return {
        init: function () {
        	fnEvent();
        	
        	//fnListShareBoard();
        }
    };

    //[Fn] 이벤트
    function fnEvent(){
		$('#rsShareBoardListSearchBtn').click(function(){
			fnSearch();
		});
        
        $("#rsShareBoardListReqMark").keydown(function(event) {
	        if (event.keyCode == 13) {
	            event.preventDefault();
	            event.stopPropagation();
	            fnSearch();
	        }
	    });
    }
    
    function fnSearch(){
    	var data = {
	        matCd : $('#rsShareBoardListMatCd').val(),
	        reqMark : $('#rsShareBoardListReqMark').val()
		};

		$rsShareBoardListGrid.paragonGridSearch(data);
    }

    function fnListShareBoard(){
        $rsShareBoardListGrid.paragonGrid({
        	url				: '/ctrl/rs/share/board/listBoard',
        	rowEditable		: false,
            cellEditable	: false,
			sortable		: true,
			rownumbers		: true,
			shrinkToFit		: false,
			height			: '700',
			postData		: {},
            colNames:['COM_NO','SH_NO','CON_ID','SUP_ID','RES_MARK','MAT_CD','SH_ID','공유자원명','내용','구분','답변완료여부','작성일'],
            colModel:[
                {editable: false,name:'COM_NO', hidden:true},
                {editable: false,name:'SH_NO', hidden:true},
                {editable: false,name:'CON_ID', hidden:true},
                {editable: false,name:'SUP_ID', hidden:true},
                {editable: false,name:'RES_MARK', hidden:true},
                {editable: false,name:'MAT_CD', hidden:true},
                {editable: false,name:'SH_ID', hidden:true},
                {editable: false,name:'SH_NM', width:"200px", align:"center"},
                {editable: false,name:'REQ_MARK', width:"600px"},
                {editable: false,name:'MAT_CD_NM', width:"200px", align:"center"},
                {editable: false,name:'ANSWER_YN', width:"200px", align:"center"},
                {editable: false,name:'IN_DT', width:"200px", align:"center"},
            ],
            pager			: "#rsShareBoardListGridNavi",
            rowClickFocus	: true,
            ondblClickRow: function(rowid){
				var rowData = $rsShareBoardListGrid.getRowData(rowid);
				
				App.prcsStart();
				rowData.modFlag = "VIEW";
		        PopApp.paragonOpenPopup({
					ajaxUrl: '/ctrl/rs/share/board/popup',
		   			id:'modalShareBoardPop',
		   			width: '800',
		   			data:rowData,
		        });
            }
        });
	}
}();

onMounted(() => {
	rsShareBoardListApp.init();
})
</script>

<style scoped>
</style>