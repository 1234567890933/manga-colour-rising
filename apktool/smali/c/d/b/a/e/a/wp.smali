.class public final synthetic Lc/d/b/a/e/a/wp;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/yp;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yp;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/wp;->a:Lc/d/b/a/e/a/yp;

    return-void
.end method


# virtual methods
.method public final a(ZJ)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/wp;->a:Lc/d/b/a/e/a/yp;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/yp;->l:Lc/d/b/a/e/a/xp;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2, p3}, Lc/d/b/a/e/a/xp;->c(ZJ)V

    :cond_0
    return-void
.end method
