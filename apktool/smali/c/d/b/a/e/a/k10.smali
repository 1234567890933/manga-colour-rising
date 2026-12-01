.class public final Lc/d/b/a/e/a/k10;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/e/a/x00;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/us1;

.field public final synthetic b:Lc/d/b/a/e/a/l10;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/l10;Lc/d/b/a/e/a/us1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/k10;->b:Lc/d/b/a/e/a/l10;

    iput-object p2, p0, Lc/d/b/a/e/a/k10;->a:Lc/d/b/a/e/a/us1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/k10;->b:Lc/d/b/a/e/a/l10;

    invoke-static {v0}, Lc/d/b/a/e/a/l10;->a(Lc/d/b/a/e/a/l10;)V

    iget-object v0, p0, Lc/d/b/a/e/a/k10;->a:Lc/d/b/a/e/a/us1;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/us1;->a(Ljava/lang/Throwable;)V

    return-void
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, Lc/d/b/a/e/a/x00;

    iget-object v0, p0, Lc/d/b/a/e/a/k10;->b:Lc/d/b/a/e/a/l10;

    invoke-static {v0}, Lc/d/b/a/e/a/l10;->a(Lc/d/b/a/e/a/l10;)V

    iget-object v0, p0, Lc/d/b/a/e/a/k10;->a:Lc/d/b/a/e/a/us1;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/us1;->b(Ljava/lang/Object;)V

    return-void
.end method
