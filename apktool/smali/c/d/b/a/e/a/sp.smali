.class public final synthetic Lc/d/b/a/e/a/sp;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ij2;


# instance fields
.field public final a:Lc/d/b/a/e/a/yp;

.field public final b:Lc/d/b/a/e/a/ij2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yp;Lc/d/b/a/e/a/ij2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/sp;->a:Lc/d/b/a/e/a/yp;

    iput-object p2, p0, Lc/d/b/a/e/a/sp;->b:Lc/d/b/a/e/a/ij2;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/jj2;
    .locals 8

    iget-object v5, p0, Lc/d/b/a/e/a/sp;->a:Lc/d/b/a/e/a/yp;

    iget-object v0, p0, Lc/d/b/a/e/a/sp;->b:Lc/d/b/a/e/a/ij2;

    .line 1
    new-instance v7, Lc/d/b/a/e/a/mp;

    iget-object v1, v5, Lc/d/b/a/e/a/yp;->b:Landroid/content/Context;

    invoke-interface {v0}, Lc/d/b/a/e/a/ij2;->zza()Lc/d/b/a/e/a/jj2;

    move-result-object v2

    iget-object v3, v5, Lc/d/b/a/e/a/yp;->p:Ljava/lang/String;

    iget v4, v5, Lc/d/b/a/e/a/yp;->q:I

    new-instance v6, Lc/d/b/a/e/a/wp;

    invoke-direct {v6, v5}, Lc/d/b/a/e/a/wp;-><init>(Lc/d/b/a/e/a/yp;)V

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/mp;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/jj2;Ljava/lang/String;ILc/d/b/a/e/a/vj2;Lc/d/b/a/e/a/wp;)V

    return-object v7
.end method
