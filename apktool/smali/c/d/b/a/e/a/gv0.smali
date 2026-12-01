.class public final Lc/d/b/a/e/a/gv0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ig;


# instance fields
.field public final a:Lc/d/b/a/e/a/ig;

.field public final b:Lc/d/b/a/e/a/ig;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ig;Lc/d/b/a/e/a/ig;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/gv0;->a:Lc/d/b/a/e/a/ig;

    iput-object p2, p0, Lc/d/b/a/e/a/gv0;->b:Lc/d/b/a/e/a/ig;

    return-void
.end method


# virtual methods
.method public final D(Lc/d/b/a/c/a;)V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/gv0;->a()Lc/d/b/a/e/a/ig;

    move-result-object v0

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ig;->D(Lc/d/b/a/c/a;)V

    return-void
.end method

.method public final Z(Lc/d/b/a/c/a;)V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/gv0;->a()Lc/d/b/a/e/a/ig;

    move-result-object v0

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ig;->Z(Lc/d/b/a/c/a;)V

    return-void
.end method

.method public final a()Lc/d/b/a/e/a/ig;
    .locals 2

    sget-object v0, Lc/d/b/a/e/a/w2;->V2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/gv0;->a:Lc/d/b/a/e/a/ig;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/gv0;->b:Lc/d/b/a/e/a/ig;

    :goto_0
    return-object v0
.end method

.method public final a0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/kg;Lc/d/b/a/e/a/jg;Ljava/lang/String;)Lc/d/b/a/c/a;
    .locals 9

    invoke-virtual {p0}, Lc/d/b/a/e/a/gv0;->a()Lc/d/b/a/e/a/ig;

    move-result-object v0

    const-string v3, ""

    const-string v4, "javascript"

    move-object v1, p1

    move-object v2, p2

    move-object v5, p5

    move-object v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    invoke-interface/range {v0 .. v8}, Lc/d/b/a/e/a/ig;->a0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/kg;Lc/d/b/a/e/a/jg;Ljava/lang/String;)Lc/d/b/a/c/a;

    move-result-object v0

    return-object v0
.end method

.method public final b0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/kg;Lc/d/b/a/e/a/jg;Ljava/lang/String;)Lc/d/b/a/c/a;
    .locals 10

    invoke-virtual {p0}, Lc/d/b/a/e/a/gv0;->a()Lc/d/b/a/e/a/ig;

    move-result-object v0

    const-string v3, ""

    const-string v4, "javascript"

    move-object v1, p1

    move-object v2, p2

    move-object v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    invoke-interface/range {v0 .. v9}, Lc/d/b/a/e/a/ig;->b0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/kg;Lc/d/b/a/e/a/jg;Ljava/lang/String;)Lc/d/b/a/c/a;

    move-result-object v0

    return-object v0
.end method

.method public final c0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/c/a;
    .locals 6

    invoke-virtual {p0}, Lc/d/b/a/e/a/gv0;->a()Lc/d/b/a/e/a/ig;

    move-result-object v0

    const-string v3, ""

    const-string v4, "javascript"

    move-object v1, p1

    move-object v2, p2

    move-object v5, p5

    invoke-interface/range {v0 .. v5}, Lc/d/b/a/e/a/ig;->c0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/c/a;

    move-result-object p1

    return-object p1
.end method

.method public final d0(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/gv0;->a()Lc/d/b/a/e/a/ig;

    move-result-object v0

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ig;->d0(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final e0(Lc/d/b/a/c/a;Landroid/view/View;)V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/gv0;->a()Lc/d/b/a/e/a/ig;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ig;->e0(Lc/d/b/a/c/a;Landroid/view/View;)V

    return-void
.end method

.method public final f0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/c/a;
    .locals 7

    invoke-virtual {p0}, Lc/d/b/a/e/a/gv0;->a()Lc/d/b/a/e/a/ig;

    move-result-object v0

    const-string v3, ""

    const-string v4, "javascript"

    move-object v1, p1

    move-object v2, p2

    move-object v5, p5

    move-object v6, p6

    invoke-interface/range {v0 .. v6}, Lc/d/b/a/e/a/ig;->f0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/c/a;

    move-result-object p1

    return-object p1
.end method

.method public final g0(Lc/d/b/a/c/a;Landroid/view/View;)V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/gv0;->a()Lc/d/b/a/e/a/ig;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ig;->g0(Lc/d/b/a/c/a;Landroid/view/View;)V

    return-void
.end method

.method public final h0(Landroid/content/Context;)Z
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/gv0;->a()Lc/d/b/a/e/a/ig;

    move-result-object v0

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ig;->h0(Landroid/content/Context;)Z

    move-result p1

    return p1
.end method
