.class public final Lb/a0/y/s/l;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/a0/y/s/k;


# instance fields
.field public final a:Lb/s/f;

.field public final b:Lb/s/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/s/b<",
            "Lb/a0/y/s/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lb/s/f;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/s/l;->a:Lb/s/f;

    new-instance v0, Lb/a0/y/s/l$a;

    invoke-direct {v0, p0, p1}, Lb/a0/y/s/l$a;-><init>(Lb/a0/y/s/l;Lb/s/f;)V

    iput-object v0, p0, Lb/a0/y/s/l;->b:Lb/s/b;

    return-void
.end method
