.class public final Lc/d/b/a/e/a/eg2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/cg2;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Lc/d/b/a/e/a/dk2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ag2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object p1, p1, Lc/d/b/a/e/a/ag2;->P0:Lc/d/b/a/e/a/dk2;

    iput-object p1, p0, Lc/d/b/a/e/a/eg2;->c:Lc/d/b/a/e/a/dk2;

    const/16 v0, 0xc

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/dk2;->f(I)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/eg2;->a:I

    invoke-virtual {p1}, Lc/d/b/a/e/a/dk2;->n()I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/eg2;->b:I

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eg2;->a:I

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/eg2;->c:Lc/d/b/a/e/a/dk2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/dk2;->n()I

    move-result v0

    :cond_0
    return v0
.end method

.method public final b()Z
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eg2;->a:I

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final zza()I
    .locals 1

    iget v0, p0, Lc/d/b/a/e/a/eg2;->b:I

    return v0
.end method
