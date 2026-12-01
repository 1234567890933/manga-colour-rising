.class public Lb/i/g/g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/i/i/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lb/i/i/a<",
        "Lb/i/g/j$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lb/i/g/c;


# direct methods
.method public constructor <init>(Lb/i/g/c;)V
    .locals 0

    iput-object p1, p0, Lb/i/g/g;->a:Lb/i/g/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, Lb/i/g/j$a;

    .line 1
    iget-object v0, p0, Lb/i/g/g;->a:Lb/i/g/c;

    invoke-virtual {v0, p1}, Lb/i/g/c;->a(Lb/i/g/j$a;)V

    return-void
.end method
