.class public Lb/m/b/x;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lb/m/b/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/m/b/z<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lb/m/b/z;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb/m/b/z<",
            "*>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/m/b/x;->a:Lb/m/b/z;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    iget-object v0, p0, Lb/m/b/x;->a:Lb/m/b/z;

    iget-object v0, v0, Lb/m/b/z;->e:Lb/m/b/c0;

    invoke-virtual {v0}, Lb/m/b/c0;->U()V

    return-void
.end method
