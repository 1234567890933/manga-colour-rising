.class public Ltech/maryandrew/mangacolorizer/AddFileActivity$i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/AddFileActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/AddFileActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 18

    move-object/from16 v1, p0

    const-string v0, "input_method"

    iget-object v2, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v3, v2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->v:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Q:Ljava/lang/String;

    const/4 v2, 0x0

    :try_start_0
    iget-object v3, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-virtual {v3, v0}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v4

    invoke-virtual {v3, v4, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    iget-object v3, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v4, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->P:Le/a/a/r;

    .line 1
    iget v4, v4, Le/a/a/r;->d:I

    .line 2
    sput v4, Ltech/maryandrew/mangacolorizer/Utils;->b:I

    const-string v5, "shared preferences"

    invoke-virtual {v3, v5, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v3

    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    const-string v5, "lastSelectedPellet"

    invoke-interface {v3, v5, v4}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 3
    sget-object v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_5

    iget-object v3, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v3, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->B:Landroid/widget/RelativeLayout;

    invoke-virtual {v3}, Landroid/widget/RelativeLayout;->getVisibility()I

    move-result v3

    const/16 v4, 0x8

    if-ne v3, v4, :cond_0

    goto/16 :goto_7

    :cond_0
    iget-object v3, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v3, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Q:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    const-string v5, ""

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/4 v6, 0x1

    if-eqz v3, :cond_1

    iget-object v3, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v3, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->v:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->requestFocus()Z

    iget-object v3, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    const v4, 0x7f120021

    invoke-static {v3, v4, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v3

    invoke-virtual {v3}, Landroid/widget/Toast;->show()V

    iget-object v3, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-virtual {v3, v0}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v0, v6, v2}, Landroid/view/inputmethod/InputMethodManager;->toggleSoftInput(II)V

    goto/16 :goto_9

    .line 4
    :cond_1
    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    .line 5
    iget-object v3, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v3, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Q:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    const v3, 0x7f120027

    invoke-virtual {v0, v3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    goto/16 :goto_8

    :cond_2
    :try_start_1
    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->D:Landroidx/core/widget/NestedScrollView;

    invoke-virtual {v0, v2, v2}, Landroidx/core/widget/NestedScrollView;->scrollTo(II)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    iget-object v3, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 6
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "context cannot be null"

    .line 7
    invoke-static {v3, v0}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->b:Lc/d/b/a/e/a/at2;

    .line 9
    new-instance v7, Lc/d/b/a/e/a/uc;

    invoke-direct {v7}, Lc/d/b/a/e/a/uc;-><init>()V

    .line 10
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v8, Lc/d/b/a/e/a/ys2;

    const-string v9, "ca-app-pub-6227804960857241/9114794615"

    invoke-direct {v8, v0, v3, v9, v7}, Lc/d/b/a/e/a/ys2;-><init>(Lc/d/b/a/e/a/at2;Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/xc;)V

    invoke-virtual {v8, v3, v2}, Lc/d/b/a/e/a/bt2;->d(Landroid/content/Context;Z)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lc/d/b/a/e/a/p;

    .line 11
    new-instance v0, Le/a/a/a;

    invoke-direct {v0, v3}, Le/a/a/a;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    .line 12
    :try_start_2
    new-instance v8, Lc/d/b/a/e/a/yf;

    invoke-direct {v8, v0}, Lc/d/b/a/e/a/yf;-><init>(Lc/d/b/a/a/y/b$c;)V

    invoke-interface {v7, v8}, Lc/d/b/a/e/a/p;->O2(Lc/d/b/a/e/a/r6;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_0

    :catch_2
    move-exception v0

    const-string v8, "Failed to add google native ad listener"

    invoke-static {v8, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 13
    :goto_0
    new-instance v0, Lc/d/b/a/a/r$a;

    invoke-direct {v0}, Lc/d/b/a/a/r$a;-><init>()V

    .line 14
    iput-boolean v6, v0, Lc/d/b/a/a/r$a;->a:Z

    .line 15
    new-instance v8, Lc/d/b/a/a/r;

    invoke-direct {v8, v0}, Lc/d/b/a/a/r;-><init>(Lc/d/b/a/a/r$a;)V

    const/16 v17, 0x0

    const/4 v14, 0x0

    .line 16
    :try_start_3
    new-instance v0, Lc/d/b/a/e/a/b5;

    new-instance v15, Lc/d/b/a/e/a/d2;

    invoke-direct {v15, v8}, Lc/d/b/a/e/a/d2;-><init>(Lc/d/b/a/a/r;)V

    const/4 v10, 0x4

    const/4 v12, -0x1

    move-object v9, v0

    move/from16 v11, v17

    move/from16 v13, v17

    move/from16 v16, v17

    invoke-direct/range {v9 .. v17}, Lc/d/b/a/e/a/b5;-><init>(IZIZILc/d/b/a/e/a/d2;ZI)V

    invoke-interface {v7, v0}, Lc/d/b/a/e/a/p;->r3(Lc/d/b/a/e/a/b5;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_1

    :catch_3
    move-exception v0

    const-string v8, "Failed to specify native ad options"

    invoke-static {v8, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    :goto_1
    new-instance v0, Le/a/a/b;

    invoke-direct {v0, v3}, Le/a/a/b;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    .line 18
    :try_start_4
    new-instance v8, Lc/d/b/a/e/a/zr2;

    invoke-direct {v8, v0}, Lc/d/b/a/e/a/zr2;-><init>(Lc/d/b/a/a/c;)V

    invoke-interface {v7, v8}, Lc/d/b/a/e/a/p;->C1(Lc/d/b/a/e/a/g;)V
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_4

    goto :goto_2

    :catch_4
    move-exception v0

    const-string v8, "Failed to set AdListener."

    invoke-static {v8, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    :goto_2
    sget-object v8, Lc/d/b/a/e/a/gs2;->a:Lc/d/b/a/e/a/gs2;

    :try_start_5
    new-instance v0, Lc/d/b/a/a/d;

    invoke-interface {v7}, Lc/d/b/a/e/a/p;->c()Lc/d/b/a/e/a/m;

    move-result-object v7

    invoke-direct {v0, v3, v7, v8}, Lc/d/b/a/a/d;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/m;Lc/d/b/a/e/a/gs2;)V
    :try_end_5
    .catch Landroid/os/RemoteException; {:try_start_5 .. :try_end_5} :catch_5

    goto :goto_3

    :catch_5
    move-exception v0

    const-string v7, "Failed to build AdLoader."

    invoke-static {v7, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Lc/d/b/a/e/a/t1;

    invoke-direct {v0}, Lc/d/b/a/e/a/t1;-><init>()V

    new-instance v7, Lc/d/b/a/a/d;

    .line 20
    new-instance v9, Lc/d/b/a/e/a/s1;

    invoke-direct {v9, v0}, Lc/d/b/a/e/a/s1;-><init>(Lc/d/b/a/e/a/t1;)V

    .line 21
    invoke-direct {v7, v3, v9, v8}, Lc/d/b/a/a/d;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/m;Lc/d/b/a/e/a/gs2;)V

    move-object v0, v7

    .line 22
    :goto_3
    new-instance v3, Lc/d/b/a/e/a/g1;

    invoke-direct {v3}, Lc/d/b/a/e/a/g1;-><init>()V

    .line 23
    iget-object v7, v3, Lc/d/b/a/e/a/g1;->d:Ljava/util/HashSet;

    const-string v8, "B3EEABB8EE11C2BE770B684D95219ECB"

    invoke-virtual {v7, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 24
    new-instance v7, Lc/d/b/a/e/a/h1;

    invoke-direct {v7, v3}, Lc/d/b/a/e/a/h1;-><init>(Lc/d/b/a/e/a/g1;)V

    .line 25
    :try_start_6
    iget-object v3, v0, Lc/d/b/a/a/d;->c:Lc/d/b/a/e/a/m;

    iget-object v8, v0, Lc/d/b/a/a/d;->a:Lc/d/b/a/e/a/gs2;

    iget-object v0, v0, Lc/d/b/a/a/d;->b:Landroid/content/Context;

    invoke-virtual {v8, v0, v7}, Lc/d/b/a/e/a/gs2;->a(Landroid/content/Context;Lc/d/b/a/e/a/h1;)Lc/d/b/a/e/a/ds2;

    move-result-object v0

    invoke-interface {v3, v0}, Lc/d/b/a/e/a/m;->T(Lc/d/b/a/e/a/ds2;)V
    :try_end_6
    .catch Landroid/os/RemoteException; {:try_start_6 .. :try_end_6} :catch_6

    goto :goto_4

    :catch_6
    move-exception v0

    const-string v3, "Failed to load ad."

    invoke-static {v3, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    :goto_4
    new-instance v0, Ljava/io/File;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v7, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-static {v7}, Ltech/maryandrew/mangacolorizer/Utils;->e(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "/Comic/"

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v7, v7, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Q:Ljava/lang/String;

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 27
    sput-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->i0:Ljava/io/File;

    .line 28
    invoke-static {}, Ltech/maryandrew/mangacolorizer/Utils;->f()Ltech/maryandrew/mangacolorizer/Utils;

    move-result-object v0

    new-instance v3, Le/a/a/c;

    sget-object v7, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v7

    iget-object v8, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v8, v8, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Q:Ljava/lang/String;

    sget-object v9, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    .line 29
    sget-object v10, Ltech/maryandrew/mangacolorizer/AddFileActivity;->i0:Ljava/io/File;

    .line 30
    invoke-direct {v3, v7, v8, v9, v10}, Le/a/a/c;-><init>(ILjava/lang/String;Ljava/util/ArrayList;Ljava/io/File;)V

    .line 31
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sput-object v3, Ltech/maryandrew/mangacolorizer/Utils;->i:Le/a/a/c;

    .line 32
    sput-boolean v6, Ltech/maryandrew/mangacolorizer/Utils;->j:Z

    .line 33
    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    new-instance v3, Le/a/a/q;

    invoke-direct {v3, v0}, Le/a/a/q;-><init>(Landroid/content/Context;)V

    iput-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->O:Le/a/a/q;

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->V:Ljava/util/ArrayList;

    move v0, v2

    :goto_5
    sget-object v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v0, v3, :cond_3

    iget-object v3, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v3, v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->V:Ljava/util/ArrayList;

    const/4 v6, 0x0

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    :cond_3
    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->O:Le/a/a/q;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->V:Ljava/util/ArrayList;

    .line 34
    iput-object v0, v3, Le/a/a/q;->c:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    sput v0, Le/a/a/q;->f:I

    .line 35
    iget-object v0, v3, Landroidx/recyclerview/widget/RecyclerView$e;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->b()V

    .line 36
    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->O:Le/a/a/q;

    .line 37
    sget-object v6, Ltech/maryandrew/mangacolorizer/AddFileActivity;->i0:Ljava/io/File;

    .line 38
    iput-object v6, v3, Le/a/a/q;->d:Ljava/io/File;

    .line 39
    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->x:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->x:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v6, Landroidx/recyclerview/widget/GridLayoutManager;

    const/4 v7, 0x3

    invoke-direct {v6, v0, v7}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v3, v6}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    sget-object v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    iput v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->U:I

    :try_start_7
    sput-boolean v2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->k0:Z

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    const v3, 0x7f0a0083

    invoke-virtual {v0, v3}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/RelativeLayout;

    iput-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->C:Landroid/widget/RelativeLayout;

    sget-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v3, 0x2

    if-ge v0, v3, :cond_4

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->C:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->C:Landroid/widget/RelativeLayout;

    new-instance v3, Ltech/maryandrew/mangacolorizer/AddFileActivity$i$a;

    invoke-direct {v3, v1}, Ltech/maryandrew/mangacolorizer/AddFileActivity$i$a;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity$i;)V

    invoke-virtual {v0, v3}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    goto :goto_6

    :cond_4
    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->C:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v4}, Landroid/widget/RelativeLayout;->setVisibility(I)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_7

    goto :goto_6

    :catch_7
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    :goto_6
    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    .line 40
    iput-boolean v2, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->R:Z

    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->u:Landroid/widget/ProgressBar;

    invoke-virtual {v3, v2}, Landroid/widget/ProgressBar;->setProgress(I)V

    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->s:Landroid/widget/TextView;

    const v6, 0x7f1200b7

    invoke-virtual {v0, v6}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->t:Landroid/widget/TextView;

    .line 41
    sget-object v6, Ltech/maryandrew/mangacolorizer/Utils;->i:Le/a/a/c;

    .line 42
    iget-object v6, v6, Le/a/a/c;->a:Ljava/lang/String;

    .line 43
    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->M:Landroid/widget/RelativeLayout;

    invoke-virtual {v3, v4}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v3, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->v:Landroid/widget/EditText;

    invoke-virtual {v3, v5}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    sget-object v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Z:Landroid/widget/FrameLayout;

    invoke-virtual {v3, v2}, Landroid/widget/FrameLayout;->setVisibility(I)V

    iput v2, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->S:I

    .line 44
    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-static {v0}, Ltech/maryandrew/mangacolorizer/Utils;->d(Landroid/content/Context;)[I

    move-result-object v2

    iput-object v2, v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->K:[I

    .line 45
    new-instance v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    iget-object v2, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-direct {v0, v2}, Ltech/maryandrew/mangacolorizer/AddFileActivity$p;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    sput-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->h0:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    new-instance v0, Ljava/lang/Thread;

    sget-object v2, Ltech/maryandrew/mangacolorizer/AddFileActivity;->h0:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

    invoke-direct {v0, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    goto :goto_9

    .line 46
    :cond_5
    :goto_7
    iget-object v0, v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    const v3, 0x7f1200ca

    invoke-static {v0, v3, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    move-result-object v0

    :goto_8
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    :goto_9
    return-void
.end method
