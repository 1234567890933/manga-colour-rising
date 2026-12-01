.class public final Lc/d/b/a/a/v/b/p;
.super Lc/d/b/a/e/a/zd;
.source ""


# instance fields
.field public final b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/bd;)V
    .locals 0

    invoke-direct {p0, p2}, Lc/d/b/a/e/a/zd;-><init>(Lc/d/b/a/e/a/bd;)V

    iput-object p1, p0, Lc/d/b/a/a/v/b/p;->b:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/s0;)Lc/d/b/a/e/a/kr2;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/s0<",
            "*>;)",
            "Lc/d/b/a/e/a/kr2;"
        }
    .end annotation

    .line 1
    iget v0, p1, Lc/d/b/a/e/a/s0;->c:I

    if-nez v0, :cond_3

    .line 2
    iget-object v0, p1, Lc/d/b/a/e/a/s0;->d:Ljava/lang/String;

    .line 3
    sget-object v1, Lc/d/b/a/e/a/w2;->l2:Lc/d/b/a/e/a/o2;

    .line 4
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 5
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1, v0}, Ljava/util/regex/Pattern;->matches(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lc/d/b/a/a/v/b/p;->b:Landroid/content/Context;

    const v1, 0xcc77c0

    invoke-static {v0, v1}, Lc/d/b/a/e/a/im;->f(Landroid/content/Context;I)Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Lc/d/b/a/e/a/l9;

    iget-object v1, p0, Lc/d/b/a/a/v/b/p;->b:Landroid/content/Context;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/l9;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/l9;->a(Lc/d/b/a/e/a/s0;)Lc/d/b/a/e/a/kr2;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 6
    iget-object p1, p1, Lc/d/b/a/e/a/s0;->d:Ljava/lang/String;

    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "Got gmscore asset response: "

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    return-object v0

    .line 8
    :cond_1
    iget-object v0, p1, Lc/d/b/a/e/a/s0;->d:Ljava/lang/String;

    .line 9
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to get gmscore asset response: "

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_2
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_1
    invoke-static {v0}, Lb/v/c;->w0(Ljava/lang/String;)V

    :cond_3
    invoke-super {p0, p1}, Lc/d/b/a/e/a/zd;->a(Lc/d/b/a/e/a/s0;)Lc/d/b/a/e/a/kr2;

    move-result-object p1

    return-object p1
.end method
