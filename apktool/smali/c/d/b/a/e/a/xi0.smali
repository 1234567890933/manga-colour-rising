.class public final Lc/d/b/a/e/a/xi0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/e/a/ir;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/wf1;

.field public final synthetic b:Lc/d/b/a/e/a/zf1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/xi0;->a:Lc/d/b/a/e/a/wf1;

    iput-object p2, p0, Lc/d/b/a/e/a/xi0;->b:Lc/d/b/a/e/a/zf1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 2

    check-cast p1, Lc/d/b/a/e/a/ir;

    iget-object v0, p0, Lc/d/b/a/e/a/xi0;->a:Lc/d/b/a/e/a/wf1;

    iget-object v1, p0, Lc/d/b/a/e/a/xi0;->b:Lc/d/b/a/e/a/zf1;

    invoke-interface {p1, v0, v1}, Lc/d/b/a/e/a/ir;->B0(Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)V

    return-void
.end method
