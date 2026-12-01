.class public final Lc/d/b/a/e/a/oa;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/f8<",
        "Lc/d/b/a/e/a/ir;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/f8;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ob;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lc/d/b/a/e/a/pa;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/pa;Lc/d/b/a/e/a/f8;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ob;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lc/d/b/a/e/a/oa;->b:Lc/d/b/a/e/a/pa;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/oa;->a:Lc/d/b/a/e/a/f8;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 1

    check-cast p1, Lc/d/b/a/e/a/ir;

    iget-object p1, p0, Lc/d/b/a/e/a/oa;->a:Lc/d/b/a/e/a/f8;

    iget-object v0, p0, Lc/d/b/a/e/a/oa;->b:Lc/d/b/a/e/a/pa;

    invoke-interface {p1, v0, p2}, Lc/d/b/a/e/a/f8;->a(Ljava/lang/Object;Ljava/util/Map;)V

    return-void
.end method
