<template>
  <div>
    <div>
      <ol class="breadcrumb pull-right"></ol>
      <h1 class="page-header"></h1>
    </div>

    <main class="mobile-content">
      <!-- 검색 영역 -->
      <div class="grid-wrapper">
        <div class="search-condition con-box">
          <div class="table_desc">
            <select id="rsShareReqListReqType" title="분류 선택">
              <option value="">전체</option>
              <option value="W">창고</option>
              <option value="C">차량</option>
              <option value="E">기자재</option>
              <option value="M">인력</option>
              <option value="O">기타</option>
            </select>
            <input type="text" id="rsShareReqListSearchTxt" placeholder="제목, 내용" />
            <a id="rsShareReqListSearchBtn" class="s_btn_wrap" style="cursor: pointer;">검색</a>
          </div>
        </div>

        <table id="rsShareReqListGrid"></table>
        <div id="rsShareReqListGridNavi"></div>

        <div class="row_auto">
          <div class="input-wrapper flex-1 small">
            <button class="btn-save" id="rsShareReqInputShowBtn" data-authrule="AUTH_NEW">자원 요청</button>
          </div>
        </div>
      </div>

      <hr class="h_bg_type" />

      <!-- 등록 폼 -->
      <div class="grid-wrapper sh-req-list-input" style="display: none;">
        <div class="search-condition con-box">
          <div class="row_auto">
            <div class="condition-title col">분류<em class="check"></em></div>
            <div class="input-check-group flex-1">
              <div class="check-box">
                <input type="radio" id="shareReqListRadioW" value="W" name="shareReqType" />
                <label for="shareReqListRadioW">창고</label>
              </div>
              <div class="check-box">
                <input type="radio" id="shareReqListRadioC" value="C" name="shareReqType" />
                <label for="shareReqListRadioC">차량</label>
              </div>
              <div class="check-box">
                <input type="radio" id="shareReqListRadioM" value="M" name="shareReqType" />
                <label for="shareReqListRadioM">인력</label>
              </div>
              <div class="check-box">
                <input type="radio" id="shareReqListRadioE" value="E" name="shareReqType" />
                <label for="shareReqListRadioE">기자재</label>
              </div>
              <div class="check-box">
                <input type="radio" id="shareReqListRadioO" value="O" name="shareReqType" />
                <label for="shareReqListRadioO">기타</label>
              </div>
            </div>
          </div>

          <div class="row_auto">
            <div class="condition-title col">연락처<em class="check"></em></div>
            <div class="input-wrapper flex-1">
              <input type="text" id="rsShareReqListPhone1" /> -
              <input type="text" id="rsShareReqListPhone2" /> -
              <input type="text" id="rsShareReqListPhone3" />
            </div>
          </div>

          <div class="row_auto">
            <div class="condition-title col">이메일</div>
            <div class="input-wrapper flex-1">
              <input type="text" id="rsShareReqListEmail" /> @
              <input type="text" id="rsShareReqListEmail2" />
              <div class="select-group">
                <select id="rsShareReqListEmailSelect">
                  <option value="">직접 입력</option>
                  <option value="naver.com">naver.com</option>
                  <option value="google.com">google.com</option>
                  <option value="hanmail.net">hanmail.net</option>
                  <option value="nate.com">nate.com</option>
                  <option value="kakao.com">kakao.com</option>
                </select>
              </div>
            </div>
          </div>

          <div class="row_auto">
            <div class="condition-title col">제목<em class="check"></em></div>
            <div class="input-wrapper flex-1">
              <input type="text" id="rsShareReqListReqSubject" />
            </div>
          </div>

          <div class="row_auto">
            <div class="condition-title col">내용<em class="check"></em></div>
            <div class="input-wrapper flex-1">
              <div class="select-group">
                <textarea id="rsShareReqListReqMark"></textarea>
              </div>
            </div>
          </div>

          <div class="row_auto">
            <div class="condition-title col">개인정보<em class="check"></em></div>
            <div class="input-wrapper flex-1">
              <div class="check-box">
                <input type="checkbox" id="rsShareReqListAgreeYn" />
                <label for="rsShareReqListAgreeYn">개인정보 수집 및 이용에 동의합니다.</label>
              </div>
            </div>
          </div>
        </div>

        <div class="row_auto">
          <div class="input-wrapper flex-1 small m-t-10">
            <button id="rsShareReqListInsertBtn" type="button" class="btn btn-sm btn-info m-r-5">요청하기</button>
            <button id="rsShareReqInputCloseBtn" type="button" class="btn btn-sm btn-info m-r-5">닫기</button>
          </div>
        </div>
      </div>

      <!-- 상세 폼 -->
      <div class="grid-wrapper sh-req-list-detail" style="display: none;">
        <dl class="qna_wrap">
          <dt id="rsShareReqDetailReqSubject"></dt>
          <dd>
            <div class="qna_wrap_inner req-detail-qna-inner">
              <div class="qna_wrap_in req-detail-qna-in">
                <span id="rsShareReqDetailConId"></span>
                <strong>
                  <em id="rsShareReqDetailPhoneNum"></em>
                  <a id="rsShareReqDetailEmail"></a>
                </strong>
              </div>

              <div class="btn_wrap_c req-detail-req-btn">
                <div class="btn_group">
                  <a id="rsShareReqDetailReqUpdateBtn">수정</a>
                  <a id="rsShareReqDetailReqDeleteBtn">삭제</a>
                </div>
              </div>
            </div>

            <textarea id="rsShareReqDetailReqMark"></textarea>
            <a id="rsShareReqDetailMatchBtn" class="complete_btn">완료처리</a>

            <!-- 답변 -->
            <div class="req-detail-answer-inner">
              <hr class="line_wrap" />
              <div class="qna_answer">
                <div class="qna_answer_in">
                  <span id="rsShareReqDetailSupId"></span>
                </div>

                <div class="btn_wrap_c req-detail-res-btn">
                  <div class="btn_group">
                    <a id="rsShareReqDetailResUpdateBtn">수정</a>
                    <a id="rsShareReqDetailResDeleteBtn">삭제</a>
                  </div>
                </div>
              </div>

              <textarea id="rsShareReqDetailResMark"></textarea>
            </div>
          </dd>
        </dl>

        <!-- 새 답변 등록 -->
        <div class="textarea_wrap req-detail-answer-new">
          <textarea id="rsShareReqListResMark"></textarea>
          <a id="rsShareReqListResInsertBtn" class="register_btn">등록</a>
        </div>
      </div>
    </main>
  </div>
</template>


<script setup>
import WMSUtil from '@/utils/wms.js'
import Util from '@/utils/paragon-util.js';
import { onMounted } from 'vue'

var RsShareReqListApp = function() {
    "use strict";
    /************************************************
     *전역 객체 선언부 (return 상위부분에 선언해야함)
     ************************************************/
	
	//세션
	var session = Util.getSession();
	//var sUserId = session.s_userId;
	//var sUserType = session.s_userType;
	var sUserId = "1";
	var sUserType = "2";
	// [El]프로그램 그리드
	var $rsShareReqListGrid = $("#rsShareReqListGrid");
	return {
        init: function () {
			fnEvent();
        	
        	//fnListShareMatchGrid();
		}
    };
    
    function fnSearch(){
    	var data = {
	        reqType : $('#rsShareReqListReqType').val(),
	        searchTxt : $('#rsShareReqListSearchTxt').val()
		};

		$rsShareReqListGrid.paragonGridSearch(data);
    }
    
    function fnEvent(){
		$('#rsShareReqListSearchBtn').click(function(){
			fnSearch();
		});
        
        $("#rsShareReqListSearchTxt").keydown(function(event) {
	        if (event.keyCode == 13) {
	            event.preventDefault();
	            event.stopPropagation();
	            fnSearch();
	        }
	    });
		
		$('#rsShareReqInputShowBtn').click(function(){
			$('.sh-req-list-detail').hide();
			$('.sh-req-list-input').show();
		});
		
		$('#rsShareReqInputCloseBtn').click(function(){
			$('.sh-req-list-input').hide();
		});
		
		// 연락처 숫자만 입력 가능 + 최대 4자리 제한
	    $("#rsShareReqListPhone1, #rsShareReqListPhone2, #rsShareReqListPhone3").on("input", function () {
	        $(this).val($(this).val().replace(/[^0-9]/g, "").slice(0, 4)); // 숫자만 입력 + 4자리 제한
	    });
	    
	    // 이메일 선택 시 자동 입력
	    $("#rsShareReqListEmailSelect").on("change", function () {
	        let selected = $(this).val();
	        if (selected) {
	            $("#rsShareReqListEmail2").val(selected).prop("readonly", true);
	        } else {
	            $("#rsShareReqListEmail2").val("").prop("readonly", false);
	        }
	    });
	    
		$('#rsShareReqListInsertBtn').click(function(){
			if(fnValidateForm()){
				if(confirm("자원요청 하시겠습니까?")){
					var param = {
						modFlag : "I",
						reqType : $("input[name='shareReqType']:checked").val(),
						phone1 : $('#rsShareReqListPhone1').val(),
						phone2 : $('#rsShareReqListPhone2').val(),
						phone3 : $('#rsShareReqListPhone3').val(),
						email : $("#rsShareReqListEmail").val()+"@"+$("#rsShareReqListEmail2").val(),
						reqSubject : $("#rsShareReqListReqSubject").val(),
						reqMark : $("#rsShareReqListReqMark").val(),
						agreeYn : "Y",
					}
					fnReqBoardSave(param);
				}
			}
		});
		
		//자원요청 수정버튼
		$('#rsShareReqDetailReqUpdateBtn').click(function(){
			var rowData = $rsShareReqListGrid.getRow();
			if(sUserId !== rowData.CON_ID){
				alert("작성자만 수정 가능합니다.");
				return;
			}
			
			var param = {
				modFlag : "U",
				reqId : rowData.REQ_ID,
				reqMark : $('#rsShareReqDetailReqMark').val()
			};
			
			if(confirm("수정 하시겠습니까?")){
				fnReqBoardSave(param);
			}
		});
		
		//자원요청 삭제버튼
		$('#rsShareReqDetailReqDeleteBtn').click(function(){
			var rowData = $rsShareReqListGrid.getRow();
			if(sUserId !== rowData.CON_ID){
				alert("작성자만 삭제 가능합니다.");
				return;
			}
			
			var param = {
				modFlag : "D",
				reqId : rowData.REQ_ID,
			};
			
			if(confirm("삭제 하시겠습니까?")){
				fnReqBoardSave(param);
			}
		});
		
		//답변등록버튼
		$('#rsShareReqListResInsertBtn').click(function(){
			var rowData = $rsShareReqListGrid.getRow();
			
			if($('#rsShareReqDetailReqMark').val().length < 5){
				alert('답변을 5자 이상 입력하세요.');
				return;
			}
			
			if(confirm("답변등록 하시겠습니까?")){
				var param = {
					modFlag : "I",
					reqId : rowData.REQ_ID,
					resMark : $("#rsShareReqListResMark").val(),
				}
				fnResBoardSave(param);
			}
		});
		
		//답변 수정버튼
		$('#rsShareReqDetailResUpdateBtn').click(function(){
			var rowData = $rsShareReqListGrid.getRow();
			if(sUserId !== rowData.SUP_ID){
				alert("답변 작성자만 수정 가능합니다.");
				return;
			}
			
			var param = {
				modFlag : "U",
				reqId : rowData.REQ_ID,
				resMark : $('#rsShareReqDetailResMark').val()
			};
			
			if(confirm("답변 수정 하시겠습니까?")){
				fnResBoardSave(param);
			}
			
		});
		
		//답변 삭제버튼
		$('#rsShareReqDetailResDeleteBtn').click(function(){
			var rowData = $rsShareReqListGrid.getRow();
			if(sUserId !== rowData.SUP_ID){
				alert("답변 작성자만 삭제 가능합니다.");
				return;
			}
			
			var param = {
				modFlag : "D",
				reqId : rowData.REQ_ID,
			};
			
			if(confirm("답변 삭제 하시겠습니까?")){
				fnResBoardSave(param);
			}
		});
		
		//매칭완료 버튼
		$('#rsShareReqDetailMatchBtn').click(function(){
			var rowData = $rsShareReqListGrid.getRow();
			if((sUserId !== rowData.CON_ID) || sUserType !== "MANAGEMENT") {
				alert("작성자만 완료 할 수 있습니다.");
				return;
			}
			
			if(confirm("완료처리 하시겠습니까?")){
				$.ajax({
					url: '/ctrl/rs/share/req/saveReqMatch',
					data: {reqId : rowData.REQ_ID},
					type: "POST",
					dataType: "json",
					success: function(result) {
						App.prcsEnd();
						alert(result.msgTxt);
						if(result.stsCd == 200){
							$('.sh-req-list-input').hide();
							$('.sh-req-list-detail').hide();
							fnReqInputFormClear();
							$rsShareReqListGrid.paragonGridReload();
						}
					}
				});
			}
		});
	}
	
	//자원요청 등록,수정,삭제
	function fnReqBoardSave(param){
		$.ajax({
			url: '/ctrl/rs/share/req/saveReqBoard',
			data: param,
			type: "POST",
			dataType: "json",
			success: function(result) {
				App.prcsEnd();
				alert(result.msgTxt);
				if(result.stsCd == 200){
					$('.sh-req-list-input').hide();
					$('.sh-req-list-detail').hide();
					fnReqInputFormClear();
					$rsShareReqListGrid.paragonGridReload();
				}
			}
		});
		
	}
	
	//답변 등록,수정,삭제
	function fnResBoardSave(param){
		$.ajax({
			url: '/ctrl/rs/share/req/saveResBoard',
			data: param,
			type: "POST",
			dataType: "json",
			success: function(result) {
				App.prcsEnd();
				alert(result.msgTxt);
				if(result.stsCd == 200){
					$('.sh-req-list-input').hide();
					$('.sh-req-list-detail').hide();
					fnReqInputFormClear();
					$rsShareReqListGrid.paragonGridReload();
				}
			}
		});
		
	}
	
	// 유효성 검사 함수
    function fnValidateForm() {
        let isValid = true;
        let errorMessage = "";

        // 연락처 필수 입력 확인
        if (!$("#rsShareReqListPhone1").val() || !$("#rsShareReqListPhone2").val() || !$("#rsShareReqListPhone3").val()) {
            errorMessage += "연락처를 모두 입력하세요.\n";
            isValid = false;
        }

        // 이메일 필수 입력 확인
        if (!$("#rsShareReqListEmail").val() || !$("#rsShareReqListEmail2").val()) {
            errorMessage += "이메일을 입력하세요.\n";
            isValid = false;
        }

        // 제목 필수 입력 확인
        if (!$("#rsShareReqListReqSubject").val()) {
            errorMessage += "제목을 입력하세요.\n";
            isValid = false;
        }

        // 내용 필수 입력 확인
        if (!$("#rsShareReqListReqMark").val()) {
            errorMessage += "내용을 입력하세요.\n";
            isValid = false;
        }

        // 개인정보 동의 확인
        if (!$("#rsShareReqListAgreeYn").prop("checked")) {
            errorMessage += "개인정보 수집 및 이용에 동의해야 합니다.\n";
            isValid = false;
        }

        if (!isValid) {
            alert(errorMessage);
        }

        return isValid;
    }
    
    function fnReqInputFormClear(){
		$('.sh-req-list-input .row_auto').find('input').prop("checked", false);
		$('.sh-req-list-input .row_auto').find('input, textarea').val('');
		$('.sh-req-list-input .row_auto').find('option:first').prop("selected", true);
		$('#shareReqListRadioW').prop('checked', true);
	}
    
    function fnListShareMatchGrid(){
        $rsShareReqListGrid.paragonGrid({
        	url				: '/ctrl/rs/share/req/listReq',
        	rowEditable		: false,
            cellEditable	: false,
			sortable		: false,
			rownumbers		: true,
			shrinkToFit		: false,
			height			: '250',
			postData		: {},
            colNames		: ['REQ_ID','REQ_TYPE','CON_ID','SUP_ID','PHONE_NUM','EMAIL','MATCH_YN','ANSWER_YN','RES_DT','REQ_MARK','RES_MARK','제목','분류','작성일','답변여부'],
            colModel		: [
                {editable: false,name:'REQ_ID', hidden:true},
                {editable: false,name:'REQ_TYPE', hidden:true},
                {editable: false,name:'CON_ID', hidden:true},
                {editable: false,name:'SUP_ID', hidden:true},
                {editable: false,name:'PHONE_NUM', hidden:true},
                {editable: false,name:'EMAIL', hidden:true},
                {editable: false,name:'MATCH_YN', hidden:true},
                {editable: false,name:'ANSWER_YN', hidden:true},
                {editable: false,name:'RES_DT', hidden:true},
                {editable: false,name:'REQ_MARK', hidden:true},
                {editable: false,name:'RES_MARK', hidden:true},
                {editable: false,name:'REQ_SUBJECT', width:"1000px", align:"center"},
                {editable: false,name:'REQ_TYPE_NM', width:"150px", align:"center"},
                {editable: false,name:'IN_DT', width:"200px", align:"center"},
                {editable: false,name:'ANSWER_YN_NM', width:"200px", align:"center"},
            ],
            pager			: "#rsShareReqListGridNavi",
            rowClickFocus	: true,
            onSelectRowEvent: function(currRowData, prevRowData){
				$('.sh-req-list-input').hide();
				$('#rsShareReqDetailMatchBtn').show();
				$('.req-detail-answer-inner').hide();
				$('.req-detail-answer-new').show();
				$('#rsShareReqDetailReqMark').prop('disabled', false);
				$('#rsShareReqDetailResMark').prop('disabled', false);
				fnReqDetailView(currRowData);
		   }
        });
	}
	
	function fnReqDetailView(rowData){
		console.log(rowData.ANSWER_YN);
		//답변완료면 완료처리버튼 숨김
		if(rowData.MATCH_YN === "Y"){
			$('#rsShareReqDetailMatchBtn').hide();
		}
		//등록자가 아니면 버튼숨김 및 수정 불가
		if(sUserId !== rowData.CON_ID){
			$('.req-detail-req-btn').hide();
			$('#rsShareReqDetailReqMark').prop('disabled', true);
			//등록자가 아니고 운영자가 아니면 완료처리버튼 숨김
			if(sUserType !== "MANAGEMENT"){
				$('#rsShareReqDetailMatchBtn').hide();
			}
		}
		//요청내용 상세
		$('#rsShareReqDetailReqSubject').text(rowData.REQ_SUBJECT);
		$('#rsShareReqDetailConId').html('<em>' + rowData.IN_DT + '</em>' + rowData.CON_ID);
		$('#rsShareReqDetailPhoneNum').text(rowData.PHONE_NUM);
		$('#rsShareReqDetailEmail').text(rowData.EMAIL);
		$('#rsShareReqDetailReqMark').val(rowData.REQ_MARK);
		
		
		//답변내용상세
		if(rowData.RES_DT){
			$('#rsShareReqDetailSupId').html(rowData.SUP_ID+' <em>' + rowData.RES_DT + '</em>');
			$('#rsShareReqDetailResMark').val(rowData.RES_MARK);
			
			//답변자가 아니면 버튼 숨김 및 수정불가
			if(sUserId !== rowData.SUP_ID){
				$('.req-detail-res-btn').hide();
				$('#rsShareReqDetailResMark').prop('disabled', true);
			}
			$('.req-detail-answer-new').hide();
			$('.req-detail-answer-inner').show();
		}

		$('.sh-req-list-detail').show();
	}
}();

onMounted(() => {
	RsShareReqListApp.init();
})
</script>

<style scoped>
</style>