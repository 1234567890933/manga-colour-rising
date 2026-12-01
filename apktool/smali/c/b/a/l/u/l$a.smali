.class public Lc/b/a/l/u/l$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/l/u/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Lc/b/a/l/u/i$d;

.field public final b:Lb/i/i/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/i/i/c<",
            "Lc/b/a/l/u/i<",
            "*>;>;"
        }
    .end annotation
.end field

.field public c:I


# direct methods
.method public constructor <init>(Lc/b/a/l/u/i$d;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/b/a/l/u/l$a$a;

    invoke-direct {v0, p0}, Lc/b/a/l/u/l$a$a;-><init>(Lc/b/a/l/u/l$a;)V

    const/16 v1, 0x96

    invoke-static {v1, v0}, Lc/b/a/r/k/a;->a(ILc/b/a/r/k/a$b;)Lb/i/i/c;

    move-result-object v0

    iput-object v0, p0, Lc/b/a/l/u/l$a;->b:Lb/i/i/c;

    iput-object p1, p0, Lc/b/a/l/u/l$a;->a:Lc/b/a/l/u/i$d;

    return-void
.end method
