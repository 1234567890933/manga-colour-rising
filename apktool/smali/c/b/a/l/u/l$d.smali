.class public Lc/b/a/l/u/l$d;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/l/u/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final a:Lc/b/a/l/u/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/l/u/m<",
            "*>;"
        }
    .end annotation
.end field

.field public final b:Lc/b/a/p/f;

.field public final synthetic c:Lc/b/a/l/u/l;


# direct methods
.method public constructor <init>(Lc/b/a/l/u/l;Lc/b/a/p/f;Lc/b/a/l/u/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/p/f;",
            "Lc/b/a/l/u/m<",
            "*>;)V"
        }
    .end annotation

    iput-object p1, p0, Lc/b/a/l/u/l$d;->c:Lc/b/a/l/u/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/b/a/l/u/l$d;->b:Lc/b/a/p/f;

    iput-object p3, p0, Lc/b/a/l/u/l$d;->a:Lc/b/a/l/u/m;

    return-void
.end method
